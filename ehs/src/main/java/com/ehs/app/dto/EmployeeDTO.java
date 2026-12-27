package com.ehs.app.dto;

import java.util.List;

import com.ehs.app.login.model.Role;
import com.fasterxml.jackson.annotation.JsonInclude;

/** An employee's code and name. plant and roleList are sent only where a list needs them. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDTO {

	private final Long id;
	private final Long employeeCode;
	private final String employeeFname;
	private final String employeeMname;
	private final String employeeLname;
	private PlantDTO plant;
	private List<Role> roleList;

	public EmployeeDTO(Long id, Long employeeCode, String employeeFname, String employeeMname, String employeeLname) {
		this.id = id;
		this.employeeCode = employeeCode;
		this.employeeFname = employeeFname;
		this.employeeMname = employeeMname;
		this.employeeLname = employeeLname;
	}

	/** null when a left join found no employee. */
	static EmployeeDTO of(Long id, Long employeeCode, String fname, String mname, String lname) {
		return id == null ? null : new EmployeeDTO(id, employeeCode, fname, mname, lname);
	}

	public Long getId() {
		return id;
	}

	public Long getEmployeeCode() {
		return employeeCode;
	}

	public String getEmployeeFname() {
		return employeeFname;
	}

	public String getEmployeeMname() {
		return employeeMname;
	}

	public String getEmployeeLname() {
		return employeeLname;
	}

	public PlantDTO getPlant() {
		return plant;
	}

	public void setPlant(PlantDTO plant) {
		this.plant = plant;
	}

	public List<Role> getRoleList() {
		return roleList;
	}

	public void setRoleList(List<Role> roleList) {
		this.roleList = roleList;
	}
}
