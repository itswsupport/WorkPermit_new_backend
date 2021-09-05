package com.ehs.app.model;

import javax.persistence.*;

@Entity
@Table(name="ehs_workMen_mst")
public class WorkMenModel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ehs_workmen_id")
	private long id;
	
	@Column(name = "ehs_workPermit_id",length = 100)
	private String workPermitID;
	
	@Column(name = "workmen_name",length = 100)
	private String workmenName;
	
	@Column(name = "workmen_InsuranceNo",length = 100)
	private long workmenInsuranceNo;
	
	public long getWorkmenInsuranceNo() {
		return workmenInsuranceNo;
	}

	public void setWorkmenInsuranceNo(long workmenInsuranceNo) {
		this.workmenInsuranceNo = workmenInsuranceNo;
	}

	@Column(name = "attendance_day_1",length = 100)
	private String day1;
	
	@Column(name = "attendance_day_2",length = 100)
	private String day2;
	
	@Column(name = "attendance_day_3",length = 100)
	private String day3;
	
	@Column(name = "attendance_day_4",length = 100)
	private String day4;
	
	@Column(name = "attendance_day_5",length = 100)
	private String day5;
	
	@Column(name = "attendance_day_6",length = 100)
	private String day6;
	
	@Column(name = "attendance_day_7",length = 100)
	private String day7;
	
	
	
	@Column(name = "ehs_reg_date",length = 50)
	private String regDate;
	
	@Column(name = "ehs_reg_time",length = 50)
	private String regTime;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getWorkPermitID() {
		return workPermitID;
	}

	public void setWorkPermitID(String workPermitID) {
		this.workPermitID = workPermitID;
	}

	public String getWorkmenName() {
		return workmenName;
	}

	public void setWorkmenName(String workmenName) {
		this.workmenName = workmenName;
	}

	

	public String getDay1() {
		return day1;
	}

	public void setDay1(String day1) {
		this.day1 = day1;
	}

	public String getDay2() {
		return day2;
	}

	public void setDay2(String day2) {
		this.day2 = day2;
	}

	public String getDay3() {
		return day3;
	}

	public void setDay3(String day3) {
		this.day3 = day3;
	}

	public String getDay4() {
		return day4;
	}

	public void setDay4(String day4) {
		this.day4 = day4;
	}

	public String getDay5() {
		return day5;
	}

	public void setDay5(String day5) {
		this.day5 = day5;
	}

	public String getDay6() {
		return day6;
	}

	public void setDay6(String day6) {
		this.day6 = day6;
	}

	public String getDay7() {
		return day7;
	}

	public void setDay7(String day7) {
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
