package com.ehs.app.service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import com.ehs.app.dto.PlantMasterDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ehs.app.baseservice.BaseService;
import com.ehs.app.dao.EhsDao;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.Role;
import com.ehs.app.login.repository.RoleRepository;
import com.ehs.app.login.repository.UserRepository;
import com.ehs.app.constants.EhsConstants.IAccessStatus;
import com.ehs.app.constants.EhsConstants.INewRoleConstants;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.NewEhsRole;
import com.ehs.app.model.NewLoginAccess;
import com.ehs.app.model.WorkPermitAccess;
import com.ehs.app.repository.NewEhsRoleRepository;
import com.ehs.app.repository.NewLoginAccessRepository;
import com.ehs.app.repository.WorkPermitSettingRepository;
@EnableAsync
@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class WorkPermitSettingServiceImpl extends BaseService implements IWorkPermitSettingService {

	@Autowired
	WorkPermitSettingRepository workPermitSettingRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	EhsDao ehsDao;
	
	@Autowired
	RoleRepository roleRepository;

	@Autowired
	NewEhsRoleRepository newEhsRoleRepository;

	@Autowired
	NewLoginAccessRepository newLoginAccessRepository;
	

	@Override
	public Object getWorkPermitAccessList() throws ApplicationException, Exception {
		return ehsDao.getAccessList();
	}

	@Override
	public Object getEmployeeList() throws ApplicationException, Exception {
		return ehsDao.getEmployeeList();
	}

	@Override
	public Object getCompanyList() throws ApplicationException, Exception {
		return ehsDao.getCompanyList();
	}

	@Override
	public Object getPlantMasterList() throws ApplicationException, Exception {
		return ehsDao.getPlantMasterList();
	}

	@Override
	public Object getNewRoleList() throws ApplicationException, Exception {
		return newEhsRoleRepository.findByStatusOrderByIdAsc(1);
	}

	/** Role Master: Active and Inactive roles. Deleted ones (-1) stay in the table but are not listed. */
	@Override
	public Object getAllNewRoleList() throws ApplicationException, Exception {
		return newEhsRoleRepository.findByStatusNotOrderByIdAsc(IAccessStatus.DELETED);
	}

	/**
	 * A new role, Active, with the next id. Names are kept in capitals; only one ACTIVE role
	 * may have a name (an Inactive or Deleted one with the same name is fine). The database
	 * enforces the same rule (uq_active_role in db/new-ehs-init.sql).
	 */
	@Override
	public void saveNewRole(String role, String description) throws ApplicationException, Exception {
		String name = cleanRoleName(role);
		String text = cleanRoleDescription(description);
		requireNoOtherActive(name, 0L);
		NewEhsRole entity = new NewEhsRole();
		entity.setId(newEhsRoleRepository.findTopByOrderByIdDesc().map(r -> r.getId() + 1).orElse(1L));
		entity.setRole(name);
		entity.setDescription(text);
		entity.setStatus(1);
		newEhsRoleRepository.saveAndFlush(entity);
	}

	/**
	 * Role Master Edit: new name and description; id and status stay. Safe for the system
	 * roles (ids 1-6) too, because login sends them by id-based key, not by this name
	 * (UserServiceImpl.rolesOf).
	 */
	@Override
	public void updateNewRole(long id, String role, String description) throws ApplicationException, Exception {
		String name = cleanRoleName(role);
		String text = cleanRoleDescription(description);
		NewEhsRole entity = findLiveRole(id);
		// Only an Active role can clash; an Inactive one is checked when it is made Active.
		if (entity.getStatus() == IAccessStatus.ACTIVE) {
			requireNoOtherActive(name, id);
		}
		entity.setRole(name);
		entity.setDescription(text);
		newEhsRoleRepository.saveAndFlush(entity);
	}

	/** Capitals, single spaces, required, at most 50 characters. */
	private String cleanRoleName(String role) throws ApplicationException {
		String name = role == null ? "" : role.trim().replaceAll("\\s+", " ").toUpperCase(Locale.ROOT);
		if (name.isEmpty()) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "Please enter the Role Name.");
		}
		if (name.length() > 50) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "Role Name can be at most 50 characters.");
		}
		return name;
	}

	private String cleanRoleDescription(String description) throws ApplicationException {
		String text = description == null ? "" : description.trim();
		if (text.length() > 255) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "Description can be at most 255 characters.");
		}
		return text;
	}

	/** The role, unless it does not exist or was Deleted. */
	private NewEhsRole findLiveRole(long id) throws ApplicationException {
		Optional<NewEhsRole> existing = newEhsRoleRepository.findById(id);
		if (!existing.isPresent() || existing.get().getStatus() == IAccessStatus.DELETED) {
			throw new ApplicationException(IResponseCode.DATA_NOT_FOUND, "This role was not found or has been deleted.");
		}
		return existing.get();
	}

	/** Refuses when another ACTIVE role (not exceptId) already has this name. */
	private void requireNoOtherActive(String name, long exceptId) throws ApplicationException {
		Optional<NewEhsRole> other = newEhsRoleRepository.findFirstByRoleIgnoreCaseAndStatusAndIdNot(name,
				IAccessStatus.ACTIVE, exceptId);
		if (other.isPresent()) {
			throw new ApplicationException(IResponseCode.EXISTING_ENTITY, "Role " + name
					+ " is already Active. Make that role Inactive first, then use this name.");
		}
	}

	/**
	 * Delete: status -1. The row stays in new_ehs_role as a record but is hidden from Role
	 * Master, Login Access and login. The six system roles (ids 1-6) cannot be deleted, and
	 * neither can a role still given to someone in Login Access.
	 */
	@Override
	public void deleteNewRole(long id) throws ApplicationException, Exception {
		NewEhsRole role = findLiveRole(id);
		if (id >= INewRoleConstants.SUPER_ADMIN && id <= INewRoleConstants.USER_ROLE) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, role.getRole()
					+ " is a system role and cannot be deleted. You can make it Inactive instead.");
		}
		Set<String> holders = new LinkedHashSet<>();
		for (NewLoginAccess access : newLoginAccessRepository.findAll()) {
			if (access.getStatus() != IAccessStatus.DELETED && access.roleIdList().contains(id)) {
				holders.add(String.valueOf(access.getEmpCode()));
			}
		}
		if (!holders.isEmpty()) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "Role " + role.getRole()
					+ " is given to employee(s) " + String.join(", ", holders)
					+ " in Login Access. Remove this role from them first (Edit), then delete it.");
		}
		role.setStatus(IAccessStatus.DELETED);
		newEhsRoleRepository.saveAndFlush(role);
	}

	/**
	 * Active (1) / Inactive (0). An inactive role is not offered in Login Access and gives
	 * nobody its pages at login. ADMIN SETTINGS (would lock everyone out of Settings) and
	 * PLANT HEAD / SAFETY OFFICER (every permit must be approved by them) cannot be switched off.
	 */
	@Override
	public void setNewRoleStatus(long id, int status) throws ApplicationException, Exception {
		if (status != 0 && status != 1) {
			throw new ApplicationException(IResponseCode.INVALID_STATUS, "Status must be 1 (Active) or 0 (Inactive).");
		}
		NewEhsRole role = findLiveRole(id);
		if (status == 0 && (id == INewRoleConstants.SUPER_ADMIN || id == INewRoleConstants.PLANT_HEAD
				|| id == INewRoleConstants.SAFETY_OFFICER || id == INewRoleConstants.USER_ROLE)) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, role.getRole()
					+ " cannot be made Inactive: the work permit system needs it.");
		}
		// Making it Active: no other Active role may have the same name.
		if (status == IAccessStatus.ACTIVE) {
			requireNoOtherActive(role.getRole(), id);
		}
		role.setStatus(status);
		newEhsRoleRepository.saveAndFlush(role);
	}

	@Override
	public Object getNewLoginAccessList() throws ApplicationException, Exception {
		return ehsDao.getNewLoginAccessList();
	}

	/** Old single endpoint: plantCode and roleId may each be one value or a comma list. */
	@Override
	public void saveNewLoginAccess(NewLoginAccess access) throws ApplicationException, Exception {
		saveNewLoginAccessMultiple(NewLoginAccess.parseList(access.getPlantCode()), NewLoginAccess.parseList(access.getRoleId()),
				access.getEmpCode(), access.getRegBy());
	}

	/**
	 * One row for the employee: plant_code "1001,1002", role_id "1,2" (every role on every plant).
	 * An employee has only one row that is not deleted; to change it, edit that row.
	 */
	@Override
	public int saveNewLoginAccessMultiple(List<Long> plantCodes, List<Long> roleIds, Long empCode, Long regBy) throws ApplicationException, Exception {
		AccessValues values = checkAccess(null, plantCodes, roleIds, empCode, IAccessStatus.ACTIVE);
		NewLoginAccess row = new NewLoginAccess();
		row.setStatus(IAccessStatus.ACTIVE);
		fillAccess(row, values, empCode, regBy);
		newLoginAccessRepository.saveAndFlush(row);
		return values.plants.size();
	}

	/** Old single edit endpoint: same as the multiple edit. */
	@Override
	public void updateNewLoginAccess(NewLoginAccess changes) throws ApplicationException, Exception {
		updateNewLoginAccessMultiple(changes.getId(), NewLoginAccess.parseList(changes.getPlantCode()),
				NewLoginAccess.parseList(changes.getRoleId()), changes.getEmpCode(), changes.getRegBy());
	}

	/** Replace the row's plants, roles and employee. It keeps its Active/Inactive status. */
	@Override
	public int updateNewLoginAccessMultiple(Long id, List<Long> plantCodes, List<Long> roleIds, Long empCode, Long regBy) throws ApplicationException, Exception {
		if (id == null) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, IResponseMessage.ACCESS_FIELDS_REQUIRED);
		}
		NewLoginAccess row = liveAccess(id).get();
		AccessValues values = checkAccess(row, plantCodes, roleIds, empCode, row.getStatus());
		fillAccess(row, values, empCode, regBy);
		newLoginAccessRepository.saveAndFlush(row);
		return values.plants.size();
	}

	/**
	 * Active (1) / Inactive (0). An inactive row gives no role at login and is never chosen as an
	 * approver. Switching a row on is refused if one of its plants already has another active
	 * PLANT HEAD / SAFETY OFFICER that this row would also be.
	 */
	@Override
	public void setNewLoginAccessStatus(long id, int status) throws ApplicationException, Exception {
		if (status != IAccessStatus.ACTIVE && status != IAccessStatus.INACTIVE) {
			throw new ApplicationException(IResponseCode.INVALID_STATUS, "Status must be 1 (Active) or 0 (Inactive).");
		}
		NewLoginAccess row = liveAccess(id).get();
		if (status == IAccessStatus.ACTIVE) {
			List<String> problems = onePerPlantProblems(id, row.plantCodeList(), row.roleIdList(), roleNames(null));
			if (!problems.isEmpty()) {
				throw new ApplicationException(IResponseCode.APPROVER_ALREADY_ASSIGNED, String.join("\n", problems));
			}
		}
		row.setStatus(status);
		newLoginAccessRepository.saveAndFlush(row);
	}

	/**
	 * Delete from the screen = status -1. The row stays in the table as a record and is shown as
	 * Deleted, but gives no role at login, is never an approver, and the employee can be added again.
	 */
	@Override
	public void deleteNewLoginAccess(long id) throws ApplicationException, Exception {
		NewLoginAccess row = liveAccess(id).get();
		row.setStatus(IAccessStatus.DELETED);
		newLoginAccessRepository.saveAndFlush(row);
	}

	/** A row that exists and is not deleted; otherwise "not found". */
	private Optional<NewLoginAccess> liveAccess(Long id) throws ApplicationException {
		Optional<NewLoginAccess> row = newLoginAccessRepository.findById(id);
		if (!row.isPresent() || row.get().getStatus() == IAccessStatus.DELETED) {
			throw new ApplicationException(IResponseCode.DATA_NOT_FOUND, IResponseMessage.DATA_NOT_FOUND);
		}
		return row;
	}

	/** Checked, cleaned values for one row: plants and roles sorted, each once, and their companies. */
	private static class AccessValues {
		List<Long> plants;
		List<Long> roles;
		String companies;
	}

	/**
	 * Everything a row must satisfy, for adding (edited = null) and editing: plants, roles and
	 * employee given and known; none of its roles is already in another row of the employee (an
	 * employee may have several rows, one per role, since the role can differ per plant); the
	 * employee is not both Approver-1 and Approver-2 on a plant; and, if the row will be Active,
	 * none of its plants already has another active Approver-1 / Approver-2 that it would also be.
	 * Each refusal is a clear message for the warning popup, and nothing is saved.
	 */
	private AccessValues checkAccess(NewLoginAccess edited, List<Long> plantCodes, List<Long> roleIds, Long empCode,
			int statusAfter) throws Exception {
		List<Long> plants = plantCodes == null ? new ArrayList<>() : NewLoginAccess.parseList(NewLoginAccess.toList(plantCodes));
		List<Long> roles = roleIds == null ? new ArrayList<>() : NewLoginAccess.parseList(NewLoginAccess.toList(roleIds));
		if (plants.isEmpty() || roles.isEmpty() || empCode == null) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, IResponseMessage.ACCESS_FIELDS_REQUIRED);
		}
		Map<Long, String> roleName = roleNames(edited);
		for (Long roleId : roles) {
			if (!roleName.containsKey(roleId)) {
				throw new ApplicationException(IResponseCode.INVALID_DATA, IResponseMessage.ACCESS_INVALID_ROLE);
			}
		}
		if (!userRepository.findByEmployeeCode(empCode).isPresent()) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, IResponseMessage.ACCESS_INVALID_EMPLOYEE);
		}
		long ignoreId = edited == null ? -1L : edited.getId();
		// An employee may have several rows (the role can differ from plant to plant), but
		// (1) a role only once per employee: more plants for it = edit that row, and
		// (2) never Approver-1 and Approver-2 on the same plant: one person cannot approve a permit twice.
		List<NewLoginAccess> otherRows = newLoginAccessRepository.findByEmpCodeAndStatusNotAndIdNot(empCode,
				IAccessStatus.DELETED, ignoreId);
		for (NewLoginAccess other : otherRows) {
			List<Long> sameRoles = new ArrayList<>(other.roleIdList());
			sameRoles.retainAll(roles);
			if (!sameRoles.isEmpty()) {
				throw new ApplicationException(IResponseCode.EXISTING_ENTITY, alreadyHasRoleMessage(other, sameRoles));
			}
		}
		String bothApprovers = bothApproversMessage(empCode, plants, roles, otherRows);
		if (bothApprovers != null) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, bothApprovers);
		}

		Map<Long, String> companyOf = new HashMap<>();
		for (PlantMasterDTO plant : ehsDao.getPlantMasterList()) {
			companyOf.put(plant.getPlantCode(), plant.getCompanyName());
		}
		List<String> problems = new ArrayList<>();
		Set<String> companies = new java.util.TreeSet<>();
		for (Long code : plants) {
			if (companyOf.containsKey(code)) {
				if (companyOf.get(code) != null) {
					companies.add(companyOf.get(code));
				}
			} else {
				problems.add("Plant " + code + " not found");
			}
		}
		if (!problems.isEmpty()) {
			throw new ApplicationException(IResponseCode.INVALID_DATA, "Nothing saved. " + String.join(". ", problems) + ".");
		}
		if (statusAfter == IAccessStatus.ACTIVE) {
			// One active PLANT HEAD / SAFETY OFFICER per plant: shown on the screen as a warning.
			List<String> taken = onePerPlantProblems(ignoreId, plants, roles, roleName);
			if (!taken.isEmpty()) {
				throw new ApplicationException(IResponseCode.APPROVER_ALREADY_ASSIGNED, String.join("\n", taken));
			}
		}
		AccessValues values = new AccessValues();
		values.plants = plants;
		values.roles = roles;
		values.companies = String.join(", ", companies);
		return values;
	}

	/**
	 * Option A: one active PLANT HEAD and one active SAFETY OFFICER per plant. For each of these
	 * two roles in `roles`, one line per other active employee who already holds it on some of
	 * `plants`, e.g. "Plant Head is already assigned for plant 1001 (Unit-1) to 101099 - NAME.
	 * Please make that employee Inactive first, then assign the other employee as Plant Head."
	 */
	private List<String> onePerPlantProblems(long ignoreId, List<Long> plants, List<Long> roles, Map<Long, String> roleName) {
		List<String> problems = new ArrayList<>();
		List<NewLoginAccess> activeRows = null;
		Map<Long, String> plantName = null;
		long[] approverRoles = { INewRoleConstants.PLANT_HEAD, INewRoleConstants.SAFETY_OFFICER };
		String[] labels = { "Approver-1", "Approver-2" }; // roles 4 (old Plant Head) and 5 (old Safety Officer)
		for (int r = 0; r < approverRoles.length; r++) {
			long roleId = approverRoles[r];
			if (!roles.contains(roleId)) {
				continue;
			}
			if (activeRows == null) {
				activeRows = newLoginAccessRepository.findByStatus(IAccessStatus.ACTIVE);
				plantName = new HashMap<>();
				for (PlantMasterDTO plant : ehsDao.getPlantMasterList()) {
					plantName.put(plant.getPlantCode(), plant.getPlantName());
				}
			}
			for (NewLoginAccess holder : activeRows) {
				if (holder.getId() == ignoreId || !holder.roleIdList().contains(roleId)) {
					continue;
				}
				// The holder may cover many plants (e.g. 1001,1003,1006,1010); only the ones asked
				// for here (e.g. 1006) are in the way.
				List<Long> holderPlants = holder.plantCodeList();
				List<String> taken = new ArrayList<>();
				List<String> takenCodes = new ArrayList<>();
				for (Long code : holderPlants) {
					if (plants.contains(code)) {
						String name = plantName.get(code);
						taken.add(name == null ? String.valueOf(code) : code + " (" + name.trim() + ")");
						takenCodes.add(String.valueOf(code));
					}
				}
				if (taken.isEmpty()) {
					continue;
				}
				String who = holder.getEmpCode() + employeeName(holder.getEmpCode());
				String codes = String.join(", ", takenCodes);
				StringBuilder line = new StringBuilder();
				line.append(labels[r]).append(" is already assigned for plant ").append(String.join(", ", taken))
						.append(" to ").append(who).append('.');
				if (taken.size() < holderPlants.size()) {
					// Other plants stay with that employee: remove only these ones.
					line.append(" That employee is ").append(labels[r]).append(" for plants ")
							.append(NewLoginAccess.toList(holderPlants).replace(",", ", "))
							.append(". Please remove plant ").append(codes)
							.append(" from that employee's Login Access first (Edit), then assign the other employee as ")
							.append(labels[r]).append(" for plant ").append(codes).append('.');
				} else {
					line.append(" Please remove plant ").append(codes)
							.append(" from that employee's Login Access (Edit) or make that employee Inactive first, then assign the other employee as ")
							.append(labels[r]).append('.');
				}
				problems.add(line.toString());
			}
		}
		return problems;
	}

	/** Role names by id: the active roles, plus the edited row's own roles (kept even if Inactive now). */
	private Map<Long, String> roleNames(NewLoginAccess edited) {
		Map<Long, String> roleName = new HashMap<>();
		for (NewEhsRole role : newEhsRoleRepository.findByStatusOrderByIdAsc(1)) {
			roleName.put(role.getId(), role.getRole());
		}
		if (edited != null) {
			for (Long id : edited.roleIdList()) {
				newEhsRoleRepository.findById(id).ifPresent(r -> roleName.putIfAbsent(r.getId(), r.getRole()));
			}
		}
		return roleName;
	}

	/**
	 * The employee already has one of these roles in another row (a role only once per employee).
	 * Says which role, on which plants, and what to do, e.g.
	 *   "JALIL SHAIKH (101895) already has APPROVER-2 for plants 1001 and 1006 in another row.
	 *    To give APPROVER-2 for more plants, please edit that row instead of adding a new one."
	 * The "\n" splits it into two paragraphs in the warning popup.
	 */
	private String alreadyHasRoleMessage(NewLoginAccess existing, List<Long> sameRoles) {
		String roles = joinWithAnd(roleNamesOf(sameRoles));
		String message = personText(existing.getEmpCode()) + " already has " + roles + " for "
				+ plantsText(existing.plantCodeList()) + " in another row.";
		if (existing.getStatus() == IAccessStatus.INACTIVE) {
			message += " That row is currently Inactive.";
		}
		return message + "\nTo give " + roles + " for more plants, please edit that row instead of adding a new one.";
	}

	/**
	 * Null when fine; otherwise the plants where this row (with the employee's other rows) would make
	 * the employee both Approver-1 (role 4) and Approver-2 (role 5), e.g.
	 *   "JALIL SHAIKH (101895) cannot be both APPROVER-1 and APPROVER-2 for plant 1002.
	 *    One person cannot approve the same work permit twice. Please choose only one of these roles for this plant."
	 */
	private String bothApproversMessage(Long empCode, List<Long> plants, List<Long> roles, List<NewLoginAccess> otherRows) {
		Set<Long> approver1Plants = new java.util.TreeSet<>();
		Set<Long> approver2Plants = new java.util.TreeSet<>();
		if (roles.contains(INewRoleConstants.PLANT_HEAD)) {
			approver1Plants.addAll(plants);
		}
		if (roles.contains(INewRoleConstants.SAFETY_OFFICER)) {
			approver2Plants.addAll(plants);
		}
		for (NewLoginAccess other : otherRows) {
			if (other.roleIdList().contains(INewRoleConstants.PLANT_HEAD)) {
				approver1Plants.addAll(other.plantCodeList());
			}
			if (other.roleIdList().contains(INewRoleConstants.SAFETY_OFFICER)) {
				approver2Plants.addAll(other.plantCodeList());
			}
		}
		approver1Plants.retainAll(approver2Plants);
		if (approver1Plants.isEmpty()) {
			return null;
		}
		List<Long> clash = new ArrayList<>(approver1Plants);
		String bothRoles = joinWithAnd(roleNamesOf(java.util.Arrays.asList(INewRoleConstants.PLANT_HEAD,
				INewRoleConstants.SAFETY_OFFICER)));
		return personText(empCode) + " cannot be both " + bothRoles + " for " + plantsText(clash) + "."
				+ "\nOne person cannot approve the same work permit twice. Please choose only one of these roles for "
				+ (clash.size() == 1 ? "this plant." : "these plants.");
	}

	/** "JALIL SHAIKH (101895)". */
	private String personText(Long empCode) {
		return userRepository.findByEmployeeCode(empCode)
				.map(u -> (u.getEmployeeFname() + " " + u.getEmployeeLname()).trim() + " (" + empCode + ")")
				.orElse("Employee " + empCode);
	}

	/** "plant 1002" / "plants 1001 and 1006". */
	private static String plantsText(List<Long> codes) {
		List<String> plants = new ArrayList<>();
		for (Long code : codes) {
			plants.add(String.valueOf(code));
		}
		return (plants.size() == 1 ? "plant " : "plants ") + joinWithAnd(plants);
	}

	/** Role names as shown in Role Master (any status). */
	private List<String> roleNamesOf(List<Long> ids) {
		List<String> names = new ArrayList<>();
		for (Long id : ids) {
			names.add(newEhsRoleRepository.findById(id).map(NewEhsRole::getRole).orElse("role " + id));
		}
		return names;
	}

	/** "A", "A and B", "A, B and C". */
	private static String joinWithAnd(List<String> items) {
		if (items.size() <= 1) {
			return items.isEmpty() ? "" : items.get(0);
		}
		return String.join(", ", items.subList(0, items.size() - 1)) + " and " + items.get(items.size() - 1);
	}

	private String employeeName(Long empCode) {
		return userRepository.findByEmployeeCode(empCode)
				.map(u -> " - " + u.getEmployeeFname() + " " + u.getEmployeeLname()).orElse("");
	}

	private void fillAccess(NewLoginAccess row, AccessValues values, Long empCode, Long regBy) {
		row.setCompanyName(values.companies);
		row.setPlantCode(NewLoginAccess.toList(values.plants));
		row.setRoleId(NewLoginAccess.toList(values.roles));
		row.setEmpCode(empCode);
		if (regBy != null) {
			row.setRegBy(regBy);
		}
		row.setRegDate(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
		row.setRegTime(LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH)));
	}

	@Override
	public Object getRolesList() throws ApplicationException, Exception {
		List<Role> empRolesList = roleRepository.findAll();
		return empRolesList;
	}

	@Override
	public void insertWorkPermitLoginAccess(WorkPermitAccess workPermitAccess) throws ApplicationException, Exception {
		workPermitSettingRepository.save(workPermitAccess);
	}

	@Override
	public Object fetchLoginAccessById(long id) throws ApplicationException, Exception {
		Optional<WorkPermitAccess> fetchLoginAccessById = workPermitSettingRepository.findById(id);
		return fetchLoginAccessById.get();
	}

	@Override
	public void updateLoginAccess(WorkPermitAccess workPermitAccess) throws ApplicationException, Exception {
		Optional<WorkPermitAccess> existLoginAccess = workPermitSettingRepository.findById(workPermitAccess.getId());
		existLoginAccess.get().setId(workPermitAccess.getId()); 
		existLoginAccess.get().setEmpCode(workPermitAccess.getEmpCode()); 
		existLoginAccess.get().setRoleId(workPermitAccess.getRoleId()); 
		workPermitSettingRepository.save(existLoginAccess.get());
	}

	@Override
	public void deleteReportingLevel(long id) throws ApplicationException, Exception {
		workPermitSettingRepository.deleteById(id);
		
	}


}
