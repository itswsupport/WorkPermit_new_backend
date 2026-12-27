-- =====================================================================================
-- Runs automatically every time the backend starts (spring.sql.init in application.properties).
-- Safe to run again and again:
--   * the tables are created only if they do not exist yet;
--   * the roles are inserted only while new_ehs_role is empty (first start), so a role
--     removed later is not brought back;
--   * new_ehs_login_access is converted to one row per employee once (each step checks first),
--     and filled from the old tables ONLY while it is completely empty, i.e. on the very
--     first start. After that, Settings > Login Access is the only way in.
-- It never changes or deletes anything in the old tables.
-- =====================================================================================

-- status: 1 Active, 0 Inactive, -1 Deleted (kept as a record, hidden in Role Master).
-- Role names are unique among ACTIVE roles only (uq_active_role below), so an Inactive or
-- Deleted "ADMIN" does not stop another "ADMIN" from being Active.
CREATE TABLE IF NOT EXISTS new_ehs_role (
  id          BIGINT       NOT NULL PRIMARY KEY,
  role        VARCHAR(50)  NOT NULL,
  description VARCHAR(255) NULL,
  status      INT          NOT NULL DEFAULT 1
);

-- active_key is 1 only for an Active role, NULL otherwise; a UNIQUE key ignores NULLs, so
-- (role, active_key) allows one Active role per name. Each step runs only when needed.
SET @step = (SELECT IF(COUNT(*) = 0,
    'ALTER TABLE new_ehs_role ADD COLUMN active_key TINYINT GENERATED ALWAYS AS (IF(status = 1, 1, NULL)) STORED',
    'DO 0')
  FROM information_schema.columns
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_role' AND column_name = 'active_key');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

-- The old rule (every name unique, Active or not) was the column's own UNIQUE, index "role".
SET @step = (SELECT IF(COUNT(*) > 0, 'ALTER TABLE new_ehs_role DROP INDEX `role`', 'DO 0')
  FROM information_schema.statistics
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_role' AND index_name = 'role');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

SET @step = (SELECT IF(COUNT(*) = 0, 'ALTER TABLE new_ehs_role ADD UNIQUE KEY uq_active_role (role, active_key)', 'DO 0')
  FROM information_schema.statistics
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_role' AND index_name = 'uq_active_role');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

-- Tables created before the Description was added get the column now (only if it is missing;
-- MySQL 8.0 has no ADD COLUMN IF NOT EXISTS, so the ALTER is built only when needed).
SET @add_description = (
  SELECT IF(COUNT(*) = 0,
            'ALTER TABLE new_ehs_role ADD COLUMN description VARCHAR(255) NULL AFTER role',
            'DO 0')
  FROM information_schema.columns
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_role' AND column_name = 'description'
);
PREPARE add_description_stmt FROM @add_description;
EXECUTE add_description_stmt;
DEALLOCATE PREPARE add_description_stmt;

-- First start only. Id 6 is USER since 2026-12-27 (was SECURITY): may raise work permits for
-- the plants of its Login Access row(s). Ids 1, 4, 5, 6 must exist; the backend keeps them Active.
INSERT IGNORE INTO new_ehs_role (id, role)
SELECT seed.id, seed.role
FROM (SELECT 1 AS id, 'ADMIN' AS role UNION ALL SELECT 2, 'VIEWER' UNION ALL SELECT 3, 'MD'
      UNION ALL SELECT 4, 'APPROVER-1' UNION ALL SELECT 5, 'APPROVER-2' UNION ALL SELECT 6, 'USER') seed
WHERE NOT EXISTS (SELECT 1 FROM new_ehs_role);

-- Id 6 still carrying the old SECURITY gate-check description gets the USER one.
UPDATE new_ehs_role
SET description = 'Can raise work permits, only for the plants given in Login Access.'
WHERE id = 6 AND (description IS NULL OR description = 'Checks work permits at the gate.');

-- A first description for the six built-in roles, only where none was ever set (NULL).
-- Roles added from Role Master always store text ('' when left empty), so this never overwrites.
UPDATE new_ehs_role SET description = CASE id
    WHEN 1 THEN 'Full access: Viewer dashboard and Admin Settings (masters, roles, login access).'
    WHEN 2 THEN 'Can view all work permits.'
    WHEN 3 THEN 'Managing Director: can view all work permits.'
    WHEN 4 THEN 'Plant Head: first approval of the work permits of their plant.'
    WHEN 5 THEN 'Safety Officer: safety check and approval of the work permits of their plant.'
  END
WHERE id BETWEEN 1 AND 5 AND description IS NULL;

-- 2026-12-27 (user's wording): Approver-1 is the Plant Head, Approver-2 the Safety Officer.
-- Only replaces the old built-in texts; a description typed in Role Master is left alone.
UPDATE new_ehs_role
SET description = 'Plant Head: first approval of the work permits of their plant.'
WHERE id = 4 AND (description IS NULL OR description = ''
                  OR description = 'Approves or rejects the work permits of their plant.');
UPDATE new_ehs_role
SET description = 'Safety Officer: safety check and approval of the work permits of their plant.'
WHERE id = 5 AND (description IS NULL OR description = ''
                  OR description = 'Safety check and approval of the work permits of their plant.');

-- plant_code "1001,1002" and role_id "1,2" are comma lists (no spaces): every role of a row on
-- every plant of that row. status: 1 Active, 0 Inactive, -1 Deleted (kept as a record).
-- Since 2026-12-27 an employee may have SEVERAL rows, because the role can differ from plant to
-- plant (e.g. APPROVER-2 on 8 plants, APPROVER-1 on 2 others). The backend (Settings > Login
-- Access) checks: a role only once per employee, never Approver-1 and Approver-2 on the same
-- plant, and one active Approver-1 / Approver-2 per plant.
CREATE TABLE IF NOT EXISTS new_ehs_login_access (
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
  KEY        ix_emp_code (emp_code)
);

-- ---------------------------------------------------------------------------------------
-- Tables made in the old shape (one row per plant x role, BIGINT plant_code / role_id) are
-- converted once. Each step looks first and does nothing if it was done already.
-- ---------------------------------------------------------------------------------------

-- 1. The old links and keys that only work with one plant / one role per row.
SET @step = (SELECT IF(COUNT(*) > 0, 'ALTER TABLE new_ehs_login_access DROP FOREIGN KEY fk_access_role', 'DO 0')
  FROM information_schema.table_constraints
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access'
    AND constraint_name = 'fk_access_role' AND constraint_type = 'FOREIGN KEY');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

SET @step = (SELECT IF(COUNT(*) > 0, 'ALTER TABLE new_ehs_login_access DROP INDEX uq_one_head_per_plant', 'DO 0')
  FROM information_schema.statistics
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access' AND index_name = 'uq_one_head_per_plant');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

SET @step = (SELECT IF(COUNT(*) > 0, 'ALTER TABLE new_ehs_login_access DROP INDEX uq_access', 'DO 0')
  FROM information_schema.statistics
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access' AND index_name = 'uq_access');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

SET @step = (SELECT IF(COUNT(*) > 0, 'ALTER TABLE new_ehs_login_access DROP INDEX fk_access_role', 'DO 0')
  FROM information_schema.statistics
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access' AND index_name = 'fk_access_role');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

SET @step = (SELECT IF(COUNT(*) > 0, 'ALTER TABLE new_ehs_login_access DROP COLUMN one_per_plant', 'DO 0')
  FROM information_schema.columns
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access' AND column_name = 'one_per_plant');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

-- 2. plant_code / role_id / company_name become text, to hold comma lists.
SET @step = (SELECT IF(COUNT(*) > 0,
    'ALTER TABLE new_ehs_login_access MODIFY COLUMN company_name VARCHAR(1000) NULL, MODIFY COLUMN plant_code VARCHAR(1000) NOT NULL, MODIFY COLUMN role_id VARCHAR(255) NOT NULL',
    'DO 0')
  FROM information_schema.columns
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access' AND column_name = 'plant_code' AND data_type = 'bigint');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

-- 3. live_key: NULL for deleted rows.
SET @step = (SELECT IF(COUNT(*) = 0,
    'ALTER TABLE new_ehs_login_access ADD COLUMN live_key TINYINT GENERATED ALWAYS AS (IF(status = -1, NULL, 1)) STORED AFTER reg_time',
    'DO 0')
  FROM information_schema.columns
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access' AND column_name = 'live_key');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

-- 4. Several rows per employee are allowed now (one per role): the old "one row per employee"
--    key uq_emp is removed, and an employee's rows are no longer merged into one.
SET @step = (SELECT IF(COUNT(*) > 0, 'ALTER TABLE new_ehs_login_access DROP INDEX uq_emp', 'DO 0')
  FROM information_schema.statistics
  WHERE table_schema = DATABASE() AND table_name = 'new_ehs_login_access' AND index_name = 'uq_emp');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;

-- ---------------------------------------------------------------------------------------
-- First start only (table completely empty): one row per employee from the old tables:
-- plant heads and safety officers (allhead_plant_master) and super-admin / admin / MD /
-- security (ehs_user_role, old ids 1,2,4,5 -> new 1,2,3,6).
-- ---------------------------------------------------------------------------------------
INSERT IGNORE INTO new_ehs_login_access (company_name, plant_code, role_id, emp_code, reg_by, reg_date, reg_time)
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
WHERE NOT EXISTS (SELECT 1 FROM new_ehs_login_access)
GROUP BY seed.emp_code;

-- ---------------------------------------------------------------------------------------
-- 2026-12-27: a file (max 10 MB) can be attached next to the comment of Approve / Reject,
-- Re-Submit and Close. Its server path is kept on that step's row; NULL = no attachment.
-- Only adds the column when missing; existing rows are not touched.
-- ---------------------------------------------------------------------------------------
SET @step = (SELECT IF(COUNT(*) = 0,
    'ALTER TABLE ehs_action_grid ADD COLUMN ehs_attachment VARCHAR(500) NULL',
    'DO 0')
  FROM information_schema.columns
  WHERE table_schema = DATABASE() AND table_name = 'ehs_action_grid' AND column_name = 'ehs_attachment');
PREPARE step_stmt FROM @step; EXECUTE step_stmt; DEALLOCATE PREPARE step_stmt;
