package com.ehs.app.login.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="email_configuration")
public class EmailConfiguration {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private long id;
	
	@Column(name="host_name")
	private String hostName;
	
	@Column(name="port_no")
	private int portNo;
	
	@Column(name="user_name")
	private String userName;
	
	@Column(name="user_password")
	private String userPassword;
	
	@Column(name="user_from")
	private String userFrom;
	
	@Column(name="reg_date")
	private String regdate;
	
	@Column(name="reg_time")
	private String regtime;
	
	@Column(name="reg_by")
	private String regBy;

	public long getId() {
		return id;
	}

	public String getHostName() {
		return hostName;
	}

	public int getPortNo() {
		return portNo;
	}

	public String getUserName() {
		return userName;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public String getUserFrom() {
		return userFrom;
	}

	public String getRegdate() {
		return regdate;
	}

	public String getRegtime() {
		return regtime;
	}

	public String getRegBy() {
		return regBy;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setHostName(String hostName) {
		this.hostName = hostName;
	}

	public void setPortNo(int portNo) {
		this.portNo = portNo;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public void setUserFrom(String userFrom) {
		this.userFrom = userFrom;
	}

	public void setRegdate(String regdate) {
		this.regdate = regdate;
	}

	public void setRegtime(String regtime) {
		this.regtime = regtime;
	}

	public void setRegBy(String regBy) {
		this.regBy = regBy;
	}
	
}
