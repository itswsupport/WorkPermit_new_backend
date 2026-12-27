package com.ehs.app.model;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@Table(name="ehs_Contractor_mst")
public class ContractorModel implements Serializable
{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ehs_contractor_id")
	private long contractorId;
	
	@Column(name = "ehs_workPermit_id")
	private long workPermitId;
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "ehs_workPermit_id", referencedColumnName = "ehs_workPermit_id" ,insertable = false, updatable = false )
	@JsonIgnore
	WorkPermitModel workPermitModel;
	
	@Column(name = "contractor_name",length = 50)
	private String contractorName;
	
	@Column(name = "contractor_contact_no",length = 50)
	private String contactNo;
	
	@Column(name = "contractor_email",length = 50)
	private String contractorEmail;

	@Column(name = "contractor_reg_date",length = 15)
	private String regDate;
	
	@Column(name = "contractor_reg_time",length = 15)
	private String regTime;
	
	@Column(name = "contractor_reg_by",length = 15)
	private String regBy;  
	
	public long getContractorId() {
		return contractorId;
	}

	public void setContractorId(long contractorId) {
		this.contractorId = contractorId;
	}

	public String getContractorName() {
		return contractorName;
	}

	public void setContractorName(String contractorName) {
		this.contractorName = contractorName;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public String getContractorEmail() {
		return contractorEmail;
	}

	public void setContractorEmail(String contractorEmail) {
		this.contractorEmail = contractorEmail;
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

	public String getRegBy() {
		return regBy;
	}

	public void setRegBy(String regBy) {
		this.regBy = regBy;
	}

	public long getWorkPermitId() {
		return workPermitId;
	}

	public void setWorkPermitId(long workPermitId) {
		this.workPermitId = workPermitId;
	}

	
}
