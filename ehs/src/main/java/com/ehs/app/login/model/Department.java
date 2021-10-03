package com.ehs.app.login.model;


import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Department Entity Class
 * @author Vishnu
 *
 */
@Entity
@Table(name="dept_mst")
public class Department implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="dept_id")
	private long id;
	
		
	 @Column(name="dept_name")
	 private String deptName;
	 
     @Column(name="dept_info")
     private String deptInfo;
  
     @Column(name="status")
     private long deptStatus;

	public Department() {
	
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getDeptInfo() {
		return deptInfo;
	}

	public void setDeptInfo(String deptInfo) {
		this.deptInfo = deptInfo;
	}

	
	public long getDeptStatus() {
		return deptStatus;
	}

	public void setDeptStatus(long deptStatus) {
		this.deptStatus = deptStatus;
	}

	
}
