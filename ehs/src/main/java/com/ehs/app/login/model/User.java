package com.ehs.app.login.model;

import java.io.Serializable;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
/**
 * Employee master entity
 * @author Vishnu
 *
 */

@Entity
@Table(name="emp_details_mst")
public class User implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="emp_id")
	private long id;
	
	@Column(name="emp_status")
	private int empStatus;
	
	@Column(name="comp_id")
	private int companyId;	
	
	@Column(name="desig_id")
	private int designaionId;
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "desig_id", referencedColumnName = "desig_id" ,insertable = false, updatable = false )
	private Designation designation;

	@Column(name="plant_id")
	private int plant_id;	
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "plant_id", referencedColumnName = "plant_id" ,insertable = false, updatable = false )
	private Plant plant;
		
	@Column(name="grade_id")
	private int gradeId;
	
	
	@Column(name = "dept_id")
	private int dept_id;
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "dept_id", referencedColumnName = "dept_id" ,insertable = false, updatable = false )
	private Department dept;
	
	@Column(name="emp_code")
	private long employeeCode;
	
	@Column(name="emp_pass")
	private String employeePassword;
	
	@Column(name="emp_fname")
	private String employeeFname;
	
	@Column(name="emp_mname")
	private String employeeMname;
	
	@Column(name="emp_lname")
	private String employeeLname;
	
	@Column(name="emp_email")
	private String employeeEmail;
	
	@Column(name="emp_mobile")
	private String employeeMobile;
	
	@Column(name="gender")
	private String employeeGender;
	
	@Column(name="emp_dob")
	private String employeeDOB;
	
	@ManyToMany(cascade = CascadeType.DETACH, fetch = FetchType.LAZY)
    @JoinTable(name = "ehs_user_role", joinColumns = @JoinColumn(name = "emp_code", referencedColumnName = "emp_code"), inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"))
    private Collection<Role> roleList;

	public User() {
		
	}
	
	public User(long id, int plant_id) {
		super();
		this.id = id;
		this.plant_id = plant_id;
	}
	
	public User(long id,long employeeCode, String employeeFname, String employeeMname, String employeeLname) {
		super();
		this.id = id;
		this.employeeCode = employeeCode;
		this.employeeFname = employeeFname;
		this.employeeMname=employeeMname;
		this.employeeLname = employeeLname;
	}
	public int getEmpStatus() {
		return empStatus;
	}
	public void setEmpStatus(int empStatus) {
		this.empStatus = empStatus;
	}
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public int getDesignaionId() {
		return designaionId;
	}

	public void setDesignaionId(int designaionId) {
		this.designaionId = designaionId;
	}


	public int getPlant_id() {
		return plant_id;
	}
	public void setPlant_id(int plant_id) {
		this.plant_id = plant_id;
	}
	public Plant getPlant() {
		return plant;
	}
	public void setPlant(Plant plant) {
		this.plant = plant;
	}
	public Department getDept() {
		return dept;
	}
	public void setDept(Department dept) {
		this.dept = dept;
	}
	public int getGradeId() {
		return gradeId;
	}

	public void setGradeId(int gradeId) {
		this.gradeId = gradeId;
	}

	public int getDept_id() {
		return dept_id;
	}

	public void setDept_id(int dept_id) {
		this.dept_id = dept_id;
	}

	public Designation getDesignation() {
		return designation;
	}
	public void setDesignation(Designation designation) {
		this.designation = designation;
	}
	public long getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(long employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getEmployeePassword() {
		return employeePassword;
	}

	public void setEmployeePassword(String employeePassword) {
		this.employeePassword = employeePassword;
	}

	public String getEmployeeFname() {
		return employeeFname;
	}

	public void setEmployeeFname(String employeeFname) {
		this.employeeFname = employeeFname;
	}

	public String getEmployeeMname() {
		return employeeMname;
	}

	public void setEmployeeMname(String employeeMname) {
		this.employeeMname = employeeMname;
	}

	public String getEmployeeLname() {
		return employeeLname;
	}

	public void setEmployeeLname(String employeeLname) {
		this.employeeLname = employeeLname;
	}

	public String getEmployeeEmail() {
		return employeeEmail;
	}

	public void setEmployeeEmail(String employeeEmail) {
		this.employeeEmail = employeeEmail;
	}

	public String getEmployeeMobile() {
		return employeeMobile;
	}

	public void setEmployeeMobile(String employeeMobile) {
		this.employeeMobile = employeeMobile;
	}

	public String getEmployeeGender() {
		return employeeGender;
	}

	public void setEmployeeGender(String employeeGender) {
		this.employeeGender = employeeGender;
	}

	public String getEmployeeDOB() {
		return employeeDOB;
	}

	public void setEmployeeDOB(String employeeDOB) {
		this.employeeDOB = employeeDOB;
	}

	public Collection<Role> getRoleList() {
		return roleList;
	}

	public void setRoleList(Collection<Role> roleList) {
		this.roleList = roleList;
	}

	

}
