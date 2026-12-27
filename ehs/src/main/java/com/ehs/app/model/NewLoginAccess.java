package com.ehs.app.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * One row of new_ehs_login_access = one employee's access: the plants and the roles, each
 * kept as a comma list without spaces (plant_code "1001,1002", role_id "1,2"), so MySQL's
 * FIND_IN_SET can search them. Every role applies on every plant of the row.
 *
 * Plants are kept by plant_code, because plant_id differs between db_ems and db_all_master.
 * The table's generated column live_key is left out on purpose: MySQL fills it.
 */
@Entity
@Table(name = "new_ehs_login_access")
public class NewLoginAccess {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	/** The companies of the plants, ", " between them. For reading only. */
	@Column(name = "company_name")
	private String companyName;

	@Column(name = "plant_code")
	private String plantCode;

	@Column(name = "role_id")
	private String roleId;

	@Column(name = "emp_code")
	private Long empCode;

	@Column(name = "status")
	private int status = 1;

	@Column(name = "reg_by")
	private Long regBy;

	@Column(name = "reg_date")
	private String regDate;

	@Column(name = "reg_time")
	private String regTime;

	/** "1001, 1002,x" -> [1001, 1002]: numbers only, each once, smallest first. */
	public static List<Long> parseList(String csv) {
		TreeSet<Long> values = new TreeSet<>();
		if (csv != null) {
			for (String part : csv.split(",")) {
				try {
					values.add(Long.parseLong(part.trim()));
				} catch (NumberFormatException e) {
					// not a number: skipped
				}
			}
		}
		return new ArrayList<>(values);
	}

	/** [1002, 1001, 1001] -> "1001,1002" */
	public static String toList(Collection<Long> values) {
		return new TreeSet<>(values).stream().map(String::valueOf).collect(Collectors.joining(","));
	}

	public List<Long> plantCodeList() {
		return parseList(plantCode);
	}

	public List<Long> roleIdList() {
		return parseList(roleId);
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getPlantCode() {
		return plantCode;
	}

	public void setPlantCode(String plantCode) {
		this.plantCode = plantCode;
	}

	public String getRoleId() {
		return roleId;
	}

	public void setRoleId(String roleId) {
		this.roleId = roleId;
	}

	public Long getEmpCode() {
		return empCode;
	}

	public void setEmpCode(Long empCode) {
		this.empCode = empCode;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Long getRegBy() {
		return regBy;
	}

	public void setRegBy(Long regBy) {
		this.regBy = regBy;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getRegTime() {
		return regTime;
	}

	public void setRegTime(String regTime) {
		this.regTime = regTime;
	}
}
