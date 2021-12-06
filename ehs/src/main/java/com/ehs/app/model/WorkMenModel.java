package com.ehs.app.model;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="ehs_workMen_attendance")
public class WorkMenModel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ehs_workmen_id")
	private long id;
	
	@Column(name = "ehs_workPermit_id",length = 20)
	private long workPermitID;
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "ehs_workPermit_id" , referencedColumnName = "ehs_workPermit_id" ,nullable=false,insertable = false,updatable = false)
	@JsonIgnore
	WorkPermitModel workPermitModel; 
	
	@Column(name = "workmen_name",length = 200)
	private String workmenName;
	
	@Column(name = "workmen_InsuranceNo",length = 100)
	private String workmenInsuranceNo;
	
	@Column(name = "attendance_day_1",length = 3)
	private int day1;
	
	@Column(name = "attendance_day_2",length = 3)
	private int day2;
	
	@Column(name = "attendance_day_3",length = 3)
	private int day3;
	
	@Column(name = "attendance_day_4",length = 3)
	private int day4;
	
	@Column(name = "attendance_day_5",length = 3)
	private int day5;
	
	@Column(name = "attendance_day_6",length = 3)
	private int day6;
	
	@Column(name = "attendance_day_7",length = 3)
	private int day7;
	
	@Column(name = "ehs_reg_date",length = 15)
	private String regDate;
	
	@Column(name = "ehs_reg_time",length = 15)
	private String regTime;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getWorkPermitID() {
		return workPermitID;
	}

	public void setWorkPermitID(long workPermitID) {
		this.workPermitID = workPermitID;
	}

	public String getWorkmenName() {
		return workmenName;
	}

	public void setWorkmenName(String workmenName) {
		this.workmenName = workmenName;
	}

	public String getWorkmenInsuranceNo() {
		return workmenInsuranceNo;
	}

	public void setWorkmenInsuranceNo(String workmenInsuranceNo) {
		this.workmenInsuranceNo = workmenInsuranceNo;
	}

	public int getDay1() {
		return day1;
	}

	public void setDay1(int day1) {
		this.day1 = day1;
	}

	public int getDay2() {
		return day2;
	}

	public void setDay2(int day2) {
		this.day2 = day2;
	}

	public int getDay3() {
		return day3;
	}

	public void setDay3(int day3) {
		this.day3 = day3;
	}

	public int getDay4() {
		return day4;
	}

	public void setDay4(int day4) {
		this.day4 = day4;
	}

	public int getDay5() {
		return day5;
	}

	public void setDay5(int day5) {
		this.day5 = day5;
	}

	public int getDay6() {
		return day6;
	}

	public void setDay6(int day6) {
		this.day6 = day6;
	}

	public int getDay7() {
		return day7;
	}

	public void setDay7(int day7) {
		this.day7 = day7;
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
