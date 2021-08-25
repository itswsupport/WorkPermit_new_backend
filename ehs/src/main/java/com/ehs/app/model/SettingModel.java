package com.ehs.app.model;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="ehs_reporting_grid_mst")
public class SettingModel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ehs_rep_levl_id")  
	private long id;
	
	@Column(name = "dept_id",length = 100)
	private int dept;
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "dept_id", referencedColumnName = "dept_id" ,insertable = false, updatable = false )
	DeptModel deptModel;
	
	public DeptModel getDeptModel() {
		return deptModel;
	}

	public void setDeptModel(DeptModel deptModel) {
		this.deptModel = deptModel;
	}

	@Column(name = "plant_id",length = 100)
	private int plant;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "plant_id", referencedColumnName = "plant_id" ,insertable = false, updatable = false )
	PlantModel plantModel;
	
	public PlantModel getPlantModel() {
		return plantModel;
	}

	public void setPlantModel(PlantModel plantModel) {
		this.plantModel = plantModel;
	}

	@Column(name = "emp_id",length = 100)
	private int empId;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "emp_id", referencedColumnName = "emp_id" ,insertable = false, updatable = false )
	EmployeeModel employeeModel;
	
	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public EmployeeModel getEmployeeModel() {
		return employeeModel;
	}

	public void setEmployeeModel(EmployeeModel employeeModel) {
		this.employeeModel = employeeModel;
	}

	@Column(name = "rep_auth_code",length = 100)
	private long authCode;
	
	@Column(name = "auth_level",length = 100)
	private int authLevel;
	
	@Column(name = "reg_date",length = 100)
	private int regDate;
	
	@Column(name = "reg_time",length = 100)
	private String reTime;
	
	@Column(name = "reg_by",length = 100)
	private String regBy;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getDept() {
		return dept;
	}

	public void setDept(int dept) {
		this.dept = dept;
	}

	public int getPlant() {
		return plant;
	}

	public void setPlant(int plant) {
		this.plant = plant;
	}

	public void setAuthCode(long authCode) {
		this.authCode = authCode;
	}

	public long getAuthCode() {
		return authCode;
	}

	public void setAuthCode(int authCode) {
		this.authCode = authCode;
	}

	public int getAuthLevel() {
		return authLevel;
	}

	public void setAuthLevel(int authLevel) {
		this.authLevel = authLevel;
	}

	public int getRegDate() {
		return regDate;
	}

	public void setRegDate(int regDate) {
		this.regDate = regDate;
	}

	public String getReTime() {
		return reTime;
	}

	public void setReTime(String reTime) {
		this.reTime = reTime;
	}

	public String getRegBy() {
		return regBy;
	}

	public void setRegBy(String regBy) {
		this.regBy = regBy;
	}

}
