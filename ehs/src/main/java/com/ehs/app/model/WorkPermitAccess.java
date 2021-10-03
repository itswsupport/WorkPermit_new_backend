package com.ehs.app.model;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.ehs.app.login.model.User;


@Entity
@Table(name="ehs_user_role")
public class WorkPermitAccess 
{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private long id;
	
	@Column(name="emp_code")
	private Long empCode;
	@OneToOne(cascade = CascadeType.DETACH, fetch= FetchType.LAZY)
	@JoinColumn(name = "emp_code", referencedColumnName = "emp_code" ,insertable = false, updatable = false )
	User user;
	
	@Column(name="role_id")
	private Long roleId;

	public WorkPermitAccess() {
		super();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Long getEmpCode() {
		return empCode;
	}

	public void setEmpCode(Long empCode) {
		this.empCode = empCode;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}

}
