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

import org.springframework.beans.factory.annotation.Autowired;

import com.ehs.app.login.model.Department;
import com.ehs.app.login.model.EmployeeModel;
import com.ehs.app.login.model.Plant;

@Entity
@Table(name="ehs_reporting_grid_mst")
public class SettingModel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ehs_rep_levl_id")  
	private long reportingId;
	
	@Column(name = "dept_id",length = 100)
	private int dept;
	@Autowired
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "dept_id", referencedColumnName = "dept_id" ,insertable = false, updatable = false )
	Department deptModel;
	
	public Department getDeptModel() {
		return deptModel;
	}

	public void setDeptModel(Department deptModel) {
		this.deptModel = deptModel;
	}

	@Column(name = "plant_id",length = 100)
	private int plant;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "plant_id", referencedColumnName = "plant_id" ,insertable = false, updatable = false )
	Plant plantModel;
	
	public Plant getPlantModel() {
		return plantModel;
	}

	public void setPlantModel(Plant plantModel) {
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


	@Column(name = "rep_auth_id",length = 100)
	private int authId;

	
	@Column(name = "auth_level",length = 100)
	private int authLevel;
	
	@Column(name = "reg_date",length = 100)
	private int regDate;
	
	@Column(name = "reg_time",length = 100)
	private String reTime;
	
	@Column(name = "reg_by",length = 100)
	private String regBy;

	public int getAuthId() {
		return authId;
	}

	public void setAuthId(int authId) {
		this.authId = authId;
	}
	
	public long getReportingId() {
		return reportingId;
	}

	public void setReportingId(long reportingId) {
		this.reportingId = reportingId;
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
	
	@Column(name = "contractor_id",length = 100)
	private int contractorId ;
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "contractor_id", referencedColumnName = "ehs_contractor_id" ,insertable = false, updatable = false )
	ContractorModel contractorModel;

	public int getContractorId() {
		return contractorId;
	}

	public void setContractorId(int contractorId) {
		this.contractorId = contractorId;
	}

	public ContractorModel getContractorModel() {
		return contractorModel;
	}

	public void setContractorModel(ContractorModel contractorModel) {
		this.contractorModel = contractorModel;
	}

}
