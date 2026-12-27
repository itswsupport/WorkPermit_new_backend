package com.ehs.app.dto;

/**
 * One row of Settings > Login Access = one employee: plants and role ids as stored
 * ("1001,1002" / "1,2"), the role names ("ADMIN SETTINGS, VIEWER") and the employee name.
 */
public class NewLoginAccessDTO {

	private final Long id;
	private final String companyName;
	private final String plantCode;
	private final String roleId;
	private final String role;
	private final Long empCode;
	private final String empName;
	/** 1 = active, 0 = inactive, -1 = deleted. */
	private final Integer status;

	public NewLoginAccessDTO(Long id, String companyName, String plantCode, String roleId, String role,
			Long empCode, String empName, Integer status) {
		this.id = id;
		this.companyName = companyName;
		this.plantCode = plantCode;
		this.roleId = roleId;
		this.role = role;
		this.empCode = empCode;
		this.empName = empName;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public String getCompanyName() {
		return companyName;
	}

	public String getPlantCode() {
		return plantCode;
	}

	public String getRoleId() {
		return roleId;
	}

	public String getRole() {
		return role;
	}

	public Long getEmpCode() {
		return empCode;
	}

	public String getEmpName() {
		return empName;
	}

	public Integer getStatus() {
		return status;
	}
}
