package com.ehs.app.dto;

/** One row of the login access list on the Settings page. */
public class WorkPermitAccessDTO {

	private final long id;
	private final Long empCode;
	private final Long roleId;
	private final EmployeeDTO user;

	/** Used by the query in EhsDao: the order of the arguments must match it. */
	public WorkPermitAccessDTO(long id, Long empCode, Long roleId, Long userId, Long userCode, String userFname,
			String userMname, String userLname, Long plantId, String plantName, String plantCode, String plantInfo) {
		this.id = id;
		this.empCode = empCode;
		this.roleId = roleId;
		this.user = EmployeeDTO.of(userId, userCode, userFname, userMname, userLname);
		if (user != null && plantId != null) {
			user.setPlant(new PlantDTO(plantId, plantName, plantCode, plantInfo));
		}
	}

	public long getId() {
		return id;
	}

	public Long getEmpCode() {
		return empCode;
	}

	public Long getRoleId() {
		return roleId;
	}

	public EmployeeDTO getUser() {
		return user;
	}
}
