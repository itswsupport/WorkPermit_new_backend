package com.ehs.app.model;


import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
@Table(name="ehs_workPermit_mst")

public class WorkPermitModel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ehs_workPermit_id")
	private long id;
	
	@Column(name = "ehs_document_ref_no",length = 100)
	private String docRefNo;

	@Column(name = "ehs_revision_no",length = 100)
	private String revisionNo;
	
	@Column(name = "ehs_Frequency",length = 100)
	private String frequency;
	
	@Column(name = "ehs_ref_no",length = 100)
	private String refNo;
	
	@Column(name = "ehs_effective_date",length = 100)
	private String effDate;
	
	@Column(name = "ehs_nature_of_work",length = 100)
	private String natureOfWork;
	
	@Column(name = "plant_id",length = 10)
	private long plantId;
	
	@Column(name = "start_date",length = 100)
	private String startDate;
	
	@Column(name = "start_time",length = 100)
	private String startTime;
	
	@Column(name = "Expected_date_completion",length = 100)
	private String complectionDate;
	
	@Column(name = "contractor_name",length = 50)
	private String contractorName;
	
	@Column(name = "contractor_contact_no",length = 50)
	private String contactNo;
	
	@Column(name = "contractor_email",length = 50)
	private String contractorEmail;
	
	@Column(name = "safety_Precautions",length = 50)
	private String safetyPrecaution;
	
	@Column(name = "protective_Equipment",length = 50)
	private String ProactiveEque;
	
	@Column(name = "work_permit_status",length = 50)
	private String workPermitStatus;
	
	@Column(name = "ehs_reg_date",length = 50)
	private String regDate;
	
	@Column(name = "ehs_reg_time",length = 50)
	private String regTime;
	
	@Column(name = "ehs_reg_by",length = 50)
	private String regBy;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDocRefNo() {
		return docRefNo;
	}

	public void setDocRefNo(String docRefNo) {
		this.docRefNo = docRefNo;
	}

	public String getRevisionNo() {
		return revisionNo;
	}

	public void setRevisionNo(String revisionNo) {
		this.revisionNo = revisionNo;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getEffDate() {
		return effDate;
	}

	public void setEffDate(String effDate) {
		this.effDate = effDate;
	}

	public String getNatureOfWork() {
		return natureOfWork;
	}

	public void setNatureOfWork(String natureOfWork) {
		this.natureOfWork = natureOfWork;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getComplectionDate() {
		return complectionDate;
	}

	public void setComplectionDate(String complectionDate) {
		this.complectionDate = complectionDate;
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

	public String getSafetyPrecaution() {
		return safetyPrecaution;
	}

	public void setSafetyPrecaution(String safetyPrecaution) {
		this.safetyPrecaution = safetyPrecaution;
	}

	public String getProactiveEque() {
		return ProactiveEque;
	}

	public void setProactiveEque(String proactiveEque) {
		ProactiveEque = proactiveEque;
	}

	public String getWorkPermitStatus() {
		return workPermitStatus;
	}

	public void setWorkPermitStatus(String workPermitStatus) {
		this.workPermitStatus = workPermitStatus;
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
	public long getPlantId() {
		return plantId;
	}

	public void setPlantId(long plantId) {
		this.plantId = plantId;
	}

	
}
