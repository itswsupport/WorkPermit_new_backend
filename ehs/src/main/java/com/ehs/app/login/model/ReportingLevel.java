package com.ehs.app.login.model;

import javax.persistence.*;

@Entity
@Table(name = "ehs_reporting_grid")
public class ReportingLevel {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name="plant_id")
	private Long plantId;
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "plant_id", referencedColumnName = "plant_id" ,insertable = false, updatable = false )
	private Plant plant;
	
	@Column(name = "auth_id")
	private long ptsAuthId;
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "auth_id", referencedColumnName = "emp_code" ,insertable = false, updatable = false )
	User repAuth;

	@Column(name = "auth_level")
	private int ptsAuthLevel;
	
	@Column(name = "auth_fromDate")
	private String ptsAuthFromDate; 
	
	@Column(name = "auth_ToDate")
	private String ptsAuthToDate;
	
	@Column(name = "auth_status")
	private int ptsAuthStatus;
	
	@Column(name = "auth_reg_by")
	private long ptsAuthRegBy;
	
	@Column(name = "auth_reg_date")
	private String ptsAuthRegDate;
	
	@Column(name = "auth_reg_time")
	private String ptsAuthRegTime;

	public ReportingLevel() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


	public long getPtsAuthId() {
		return ptsAuthId;
	}

	public void setPtsAuthId(long ptsAuthId) {
		this.ptsAuthId = ptsAuthId;
	}

	public User getRepAuth() {
		return repAuth;
	}

	public void setRepAuth(User repAuth) {
		this.repAuth = repAuth;
	}


	public int getPtsAuthLevel() {
		return ptsAuthLevel;
	}

	public void setPtsAuthLevel(int ptsAuthLevel) {
		this.ptsAuthLevel = ptsAuthLevel;
	}

	public String getPtsAuthFromDate() {
		return ptsAuthFromDate;
	}

	public void setPtsAuthFromDate(String ptsAuthFromDate) {
		this.ptsAuthFromDate = ptsAuthFromDate;
	}

	public String getPtsAuthToDate() {
		return ptsAuthToDate;
	}

	public void setPtsAuthToDate(String ptsAuthToDate) {
		this.ptsAuthToDate = ptsAuthToDate;
	}

	public int getPtsAuthStatus() {
		return ptsAuthStatus;
	}

	public void setPtsAuthStatus(int ptsAuthStatus) {
		this.ptsAuthStatus = ptsAuthStatus;
	}

	public long getPtsAuthRegBy() {
		return ptsAuthRegBy;
	}

	public void setPtsAuthRegBy(long ptsAuthRegBy) {
		this.ptsAuthRegBy = ptsAuthRegBy;
	}

	public String getPtsAuthRegDate() {
		return ptsAuthRegDate;
	}

	public void setPtsAuthRegDate(String ptsAuthRegDate) {
		this.ptsAuthRegDate = ptsAuthRegDate;
	}

	public String getPtsAuthRegTime() {
		return ptsAuthRegTime;
	}

	public void setPtsAuthRegTime(String ptsAuthRegTime) {
		this.ptsAuthRegTime = ptsAuthRegTime;
	}

	public Long getPlantId() {
		return plantId;
	}

	public void setPlantId(Long plantId) {
		this.plantId = plantId;
	}

	public Plant getPlant() {
		return plant;
	}

	public void setPlant(Plant plant) {
		this.plant = plant;
	}
	
}
