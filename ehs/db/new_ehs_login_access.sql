-- =====================================================================================
-- New login access for the Work Permit system                         (db_ems, MySQL 8)
--
-- Creates two NEW tables and fills them from the current setup. Nothing existing is
-- changed or deleted: ehs_role, ehs_user_role and allhead_plant_master stay as they are.
--
--   new_ehs_role          the roles: SUPER-ADMIN, ADMIN, MD, PLANT HEAD, SAFETY OFFICER, SECURITY
--   new_ehs_login_access  company -> plant -> role -> employee
--
-- Plants are stored by plant_code (1001, 1041 ...), because plant_id is NOT the same in
-- db_ems.plant_mst and db_all_master.plant_mst (e.g. 1041 is 10 in one and 5 in the other).
--
-- Run it once, top to bottom, in MySQL Workbench. Step 5 shows what was loaded.
-- =====================================================================================

USE db_ems;

-- 1. Roles -------------------------------------------------------------------------------
-- The ids are fixed on purpose: the backend and the one-per-plant rule below refer to them.
CREATE TABLE new_ehs_role (
  id          BIGINT       NOT NULL PRIMARY KEY,
  role        VARCHAR(50)  NOT NULL UNIQUE,
  description VARCHAR(255) NULL,
  status      INT          NOT NULL DEFAULT 1
);

INSERT INTO new_ehs_role (id, role, description) VALUES
  (1, 'ADMIN SETTINGS', 'Full access: Viewer dashboard and Admin Settings (masters, roles, login access).'),
  (2, 'VIEWER',         'Can view all work permits.'),
  (3, 'MD',             'Managing Director: can view all work permits.'),
  (4, 'PLANT HEAD',     'Approves or rejects the work permits of their plant.'),
  (5, 'SAFETY OFFICER', 'Safety check and approval of the work permits of their plant.'),
  (6, 'SECURITY',       'Checks work permits at the gate.');

-- Already have the table without a description? Run this once instead of the CREATE above:
--   ALTER TABLE new_ehs_role ADD COLUMN description VARCHAR(255) NULL AFTER role;

-- 2. Login access: ONE ROW PER EMPLOYEE --------------------------------------------------
-- plant_code "1001,1002" and role_id "1,2" are comma lists without spaces; every role applies
-- on every plant of the row. status: 1 Active, 0 Inactive, -1 Deleted (kept as a record).
-- Only one row that is not deleted per employee (live_key is NULL for deleted rows).
-- One active PLANT HEAD / SAFETY OFFICER per plant is checked by the backend.
CREATE TABLE new_ehs_login_access (
  id           BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
  company_name VARCHAR(1000) NULL,
  plant_code   VARCHAR(1000) NOT NULL,
  role_id      VARCHAR(255)  NOT NULL,
  emp_code     BIGINT        NOT NULL,
  status       INT           NOT NULL DEFAULT 1,
  reg_by       BIGINT        NULL,
  reg_date     VARCHAR(15)   NULL,
  reg_time     VARCHAR(15)   NULL,
  live_key     TINYINT GENERATED ALWAYS AS (IF(status = -1, NULL, 1)) STORED,
  UNIQUE KEY uq_emp      (emp_code, live_key),
  KEY        ix_emp_code (emp_code)
);

-- 3. Fill it from the old tables, one row per employee ------------------------------------
-- Plant heads and safety officers (allhead_plant_master); super-admins, admins, MD and
-- security (ehs_user_role, for their own plant). Old role ids -> new: 1 -> 1, 2 -> 2,
-- 4 MD -> 3, 5 SECURITY -> 6. Old USER (3) is not copied: everybody is a USER by default.
INSERT INTO new_ehs_login_access (company_name, plant_code, role_id, emp_code, reg_by, reg_date, reg_time)
SELECT GROUP_CONCAT(DISTINCT seed.company_name ORDER BY seed.company_name SEPARATOR ', '),
       GROUP_CONCAT(DISTINCT seed.plant_code ORDER BY seed.plant_code SEPARATOR ','),
       GROUP_CONCAT(DISTINCT seed.role_id ORDER BY seed.role_id SEPARATOR ','),
       seed.emp_code, 0,
       DATE_FORMAT(CURDATE(), '%Y-%m-%d'), DATE_FORMAT(NOW(), '%h:%i %p')
FROM (
  SELECT m.company_name, a.plant_code, 4 AS role_id, a.plant_head_id AS emp_code
  FROM allhead_plant_master a
  LEFT JOIN db_all_master.plant_mst m ON m.plant_code = a.plant_code
  WHERE a.plant_code IS NOT NULL AND a.plant_head_id > 0
  UNION ALL
  SELECT m.company_name, a.plant_code, 5, a.safety_officer_coo
  FROM allhead_plant_master a
  LEFT JOIN db_all_master.plant_mst m ON m.plant_code = a.plant_code
  WHERE a.plant_code IS NOT NULL AND a.safety_officer_coo > 0
  UNION ALL
  SELECT m.company_name, p.plant_code,
         CASE ur.role_id WHEN 1 THEN 1 WHEN 2 THEN 2 WHEN 4 THEN 3 WHEN 5 THEN 6 END,
         ur.emp_code
  FROM ehs_user_role ur
  JOIN emp_details_mst e ON e.emp_code = ur.emp_code
  JOIN plant_mst p       ON p.plant_id = e.plant_id
  LEFT JOIN db_all_master.plant_mst m ON m.plant_code = p.plant_code
  WHERE ur.role_id IN (1, 2, 4, 5)
) seed
GROUP BY seed.emp_code;

-- 4. Check what was loaded ---------------------------------------------------------------
SELECT a.id, a.company_name, a.plant_code, a.role_id, a.emp_code,
       CONCAT(e.emp_fname, ' ', e.emp_lname) AS emp_name, a.status
FROM new_ehs_login_access a
LEFT JOIN emp_details_mst e ON e.emp_code = a.emp_code
ORDER BY a.emp_code;

-- Who is plant head (4) of plant 1001?
SELECT emp_code FROM new_ehs_login_access
WHERE status = 1 AND FIND_IN_SET('1001', plant_code) > 0 AND FIND_IN_SET('4', role_id) > 0;

-- To undo everything (only if needed):
--   DROP TABLE new_ehs_login_access;
--   DROP TABLE new_ehs_role;
