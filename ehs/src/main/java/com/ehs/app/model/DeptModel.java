package com.ehs.app.model;

import javax.persistence.*;

@Entity
@Table(name="dept_mst")
public class DeptModel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="dept_id ")
	private long deptId;
	
	@Column(name = "dept_info ",length = 100)
	private String deptInfo;
	
	@Column(name = "dept_name",length = 50)
	private String deptName;

	
	public String getDeptInfo() {
		return deptInfo;
	}

	public void setDeptInfo(String deptInfo) {
		this.deptInfo = deptInfo;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public long getDeptId() {
		return deptId;
	}

	public void setDeptId(long deptId) {
		this.deptId = deptId;
	}
	
}
