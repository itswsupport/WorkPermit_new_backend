package com.ehs.app.dao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import org.springframework.stereotype.Repository;

import com.ehs.app.dto.CompanyDTO;
import com.ehs.app.dto.ContractorDTO;
import com.ehs.app.dto.EmployeeDTO;
import com.ehs.app.dto.NewLoginAccessDTO;
import com.ehs.app.dto.PlantMasterDTO;
import com.ehs.app.dto.WorkPermitAccessDTO;
import com.ehs.app.dto.WorkPermitActionDTO;
import com.ehs.app.dto.WorkPermitListDTO;
import com.ehs.app.login.model.Role;
import com.ehs.app.model.NewLoginAccess;


/**
 * Queries behind the lists. Each selects straight into a DTO, so a list costs a fixed number of
 * queries. Loading the entities instead runs several more queries for every row.
 */
@Repository
public class EhsDao {
	
	private static final String ACTION_SELECT = "select new com.ehs.app.dto.WorkPermitActionDTO("
			+ "a.id, a.ehsId, a.empCode, a.ehsActionAuthoId, a.ehsLevelOf, a.ehsAction, a.ehsComment, "
			+ "a.ehsActionDate, a.ehsActionTime, "
			+ "u.id, u.employeeCode, u.employeeFname, u.employeeMname, u.employeeLname, "
			+ "h.id, h.employeeCode, h.employeeFname, h.employeeMname, h.employeeLname, a.ehsAttachment) "
			+ "from WorkPermitAction a left join a.user u left join a.ehsactionEmpCode h ";

	@PersistenceContext
	EntityManager entityManager;

	/** Permits raised by one employee, newest first. */
	public List<WorkPermitListDTO> getPendingRequestList(int status, long emp_code) {
		Map<String, Object> params = new HashMap<>();
		params.put("status", status);
		params.put("empCode", emp_code);
		return getPermits("w.workPermitStatus = :status and w.regBy = :empCode", params);
	}

	/** Everyone's permits in one status, newest first. */
	public List<WorkPermitListDTO> getPermitsByStatus(int status) {
		return getPermits("w.workPermitStatus = :status", Collections.singletonMap("status", status));
	}

	/**
	 * Permits in one status for some plants only (a VIEWER's plants), newest first. Plants are
	 * given by plant code, as new_ehs_login_access keeps them; a permit stores the plant_id.
	 */
	public List<WorkPermitListDTO> getPermitsByStatusAndPlantCodes(int status, List<String> plantCodes) {
		if (plantCodes.isEmpty()) {
			return new ArrayList<>();
		}
		Map<String, Object> params = new HashMap<>();
		params.put("status", status);
		params.put("codes", plantCodes);
		return getPermits("w.workPermitStatus = :status and w.plantId in "
				+ "(select pl.plantId from Plant pl where trim(pl.plantCode) in (:codes))", params);
	}

	public List<WorkPermitListDTO> getPermitsByIds(List<Long> ids) {
		if (ids.isEmpty()) {
			return new ArrayList<>();
		}
		return getPermits("w.id in (:ids)", Collections.singletonMap("ids", ids));
	}

	/** An approver's queue, newest first, each row with its permit. */
	public List<WorkPermitActionDTO> getApprovals(int ehs_action, long ehs_action_autho, int ehs_autho_level) {
		Map<String, Object> params = new HashMap<>();
		params.put("action", ehs_action);
		params.put("autho", ehs_action_autho);
		params.put("level", ehs_autho_level);
		String filter = "a.ehsAction = :action and a.ehsActionAuthoId = :autho and a.ehsLevelOf = :level";

		List<WorkPermitActionDTO> approvals = query(ACTION_SELECT + "where " + filter + " order by a.id desc",
				WorkPermitActionDTO.class, params);

		Map<Long, WorkPermitListDTO> permits = new HashMap<>();
		for (WorkPermitListDTO permit : getPermits(
				"w.id in (select a.ehsId from WorkPermitAction a where " + filter + ")", params)) {
			permits.put(permit.getId(), permit);
		}
		for (WorkPermitActionDTO approval : approvals) {
			approval.setWorkPermitModel(permits.get(approval.getEhsId()));
		}
		return approvals;
	}

	/** Every step of one permit, oldest first. */
	public List<WorkPermitActionDTO> getHistory(long work_id) {
		return query(ACTION_SELECT + "where a.ehsId = :workId order by a.id", WorkPermitActionDTO.class,
				Collections.singletonMap("workId", work_id));
	}

	public List<EmployeeDTO> getEmployeeList() {
		return query("select new com.ehs.app.dto.EmployeeDTO("
				+ "u.id, u.employeeCode, u.employeeFname, u.employeeMname, u.employeeLname) from User u",
				EmployeeDTO.class, Collections.emptyMap());
	}

	/** Login access rows, each employee with all of their roles. */
	public List<WorkPermitAccessDTO> getAccessList() {
		List<WorkPermitAccessDTO> accessList = query("select new com.ehs.app.dto.WorkPermitAccessDTO("
				+ "a.id, a.empCode, a.roleId, "
				+ "u.id, u.employeeCode, u.employeeFname, u.employeeMname, u.employeeLname, "
				+ "p.plantId, p.plantName, p.plantCode, p.plantInfo) "
				+ "from WorkPermitAccess a left join a.user u left join u.plant p order by a.id",
				WorkPermitAccessDTO.class, Collections.emptyMap());

		Map<Long, Role> roles = new HashMap<>();
		for (Role role : query("select r from Role r", Role.class, Collections.emptyMap())) {
			roles.put(role.getId(), role);
		}
		Map<Long, List<Role>> rolesByEmployee = new HashMap<>();
		for (WorkPermitAccessDTO access : accessList) {
			List<Role> employeeRoles = rolesByEmployee.computeIfAbsent(access.getEmpCode(), k -> new ArrayList<>());
			Role role = roles.get(access.getRoleId());
			if (role != null) {
				employeeRoles.add(role);
			}
			if (access.getUser() != null) {
				access.getUser().setRoleList(employeeRoles);
			}
		}
		return accessList;
	}

	/**
	 * The companies from the shared master database. company_mst has one row per plant,
	 * so the same company comes back once per plant: distinct keeps one row per company.
	 */
	public List<CompanyDTO> getCompanyList() {
		List<CompanyDTO> companies = new ArrayList<>();
		for (Object row : entityManager.createNativeQuery("select distinct company_name, company_short_name "
				+ "from db_all_master.company_mst where status = 1 order by company_name").getResultList()) {
			Object[] cols = (Object[]) row;
			companies.add(new CompanyDTO((String) cols[0], (String) cols[1]));
		}
		return companies;
	}

	/** The plants from the shared master database, grouped by company. */
	public List<PlantMasterDTO> getPlantMasterList() {
		List<PlantMasterDTO> plants = new ArrayList<>();
		for (Object row : entityManager.createNativeQuery("select plant_id, plant_code, plant_name, company_name, "
				+ "plant_city, plant_state from db_all_master.plant_mst where status = 1 "
				+ "order by company_name, plant_code").getResultList()) {
			Object[] cols = (Object[]) row;
			plants.add(new PlantMasterDTO(toLong(cols[0]), toLong(cols[1]), (String) cols[2], (String) cols[3],
					(String) cols[4], (String) cols[5]));
		}
		return plants;
	}

	/**
	 * Settings > Login Access: one line per row (= per employee) of new_ehs_login_access, active (1),
	 * inactive (0) and deleted (-1, listed last). Role ids "1,2" are turned into "ADMIN SETTINGS, VIEWER".
	 */
	public List<NewLoginAccessDTO> getNewLoginAccessList() {
		Map<Long, String> roleName = new HashMap<>();
		for (Object row : entityManager.createNativeQuery("select id, role from new_ehs_role").getResultList()) {
			Object[] cols = (Object[]) row;
			roleName.put(toLong(cols[0]), (String) cols[1]);
		}
		List<NewLoginAccessDTO> list = new ArrayList<>();
		for (Object row : entityManager.createNativeQuery("select a.id, a.company_name, a.plant_code, a.role_id, a.emp_code, "
				+ "(select max(concat(e.emp_fname, ' ', e.emp_lname)) from emp_details_mst e where e.emp_code = a.emp_code), "
				+ "a.status "
				+ "from new_ehs_login_access a "
				+ "order by (a.status = -1), a.emp_code, a.id").getResultList()) {
			Object[] cols = (Object[]) row;
			String roleIds = (String) cols[3];
			List<String> names = new ArrayList<>();
			for (Long id : NewLoginAccess.parseList(roleIds)) {
				names.add(roleName.getOrDefault(id, String.valueOf(id)));
			}
			Long status = toLong(cols[6]);
			list.add(new NewLoginAccessDTO(toLong(cols[0]), (String) cols[1], (String) cols[2], roleIds,
					String.join(", ", names), toLong(cols[4]), (String) cols[5],
					status == null ? null : status.intValue()));
		}
		return list;
	}

	private static Long toLong(Object value) {
		return value == null ? null : ((Number) value).longValue();
	}

	/** Two queries whatever the number of rows: the permits, then all their contractors. */
	private List<WorkPermitListDTO> getPermits(String where, Map<String, ?> params) {
		List<WorkPermitListDTO> permits = query("select new com.ehs.app.dto.WorkPermitListDTO("
				+ "w.id, w.natureOfWork, w.plantId, w.startDate, w.startTime, w.complectionDate, "
				+ "w.workPermitStatus, w.regDate, w.regTime, w.regBy, "
				+ "p.plantId, p.plantName, p.plantCode, p.plantInfo) "
				+ "from WorkPermitModel w left join w.plant p where " + where + " order by w.id desc",
				WorkPermitListDTO.class, params);

		Map<Long, WorkPermitListDTO> byId = new HashMap<>();
		for (WorkPermitListDTO permit : permits) {
			byId.put(permit.getId(), permit);
		}
		// Oldest first: the screens show the last contractor in the list.
		for (ContractorDTO contractor : query("select new com.ehs.app.dto.ContractorDTO("
				+ "c.workPermitId, c.contractorId, c.contractorName, c.contactNo, c.contractorEmail) "
				+ "from ContractorModel c join c.workPermitModel w where " + where + " order by c.contractorId",
				ContractorDTO.class, params)) {
			WorkPermitListDTO permit = byId.get(contractor.getWorkPermitId());
			if (permit != null) {
				permit.getContractorModelList().add(contractor);
			}
		}
		return permits;
	}

	private <T> List<T> query(String jpql, Class<T> type, Map<String, ?> params) {
		TypedQuery<T> query = entityManager.createQuery(jpql, type);
		params.forEach(query::setParameter);
		return query.getResultList();
	}

}
