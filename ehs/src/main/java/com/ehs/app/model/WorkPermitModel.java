package com.ehs.app.model;


import java.io.Serializable;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import com.ehs.app.login.model.Plant;
import javax.persistence.OneToOne;

@Entity
@Table(name="ehs_work_permit_mst")

public class WorkPermitModel implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ehs_workPermit_id")
	private long id;
	
	@OneToMany(mappedBy = "workPermitModel")
	Collection<WorkMenModel> workMenModelList;  
	
	@OneToOne(mappedBy = "workPermitModel")
	ContractorModel contractorModel;  
	
	@Column(name = "ehs_nature_of_work",length = 500)
	private String natureOfWork;

	@Column(name = "party_type",length = 50)
	private String partyType;
	
	@Column(name = "plant_id",length = 10)
	private int plantId;
	@OneToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "plant_id", referencedColumnName = "plant_id" ,insertable = false, updatable = false )
	Plant plant; 
	
	
	@Column(name = "start_date",length = 15)
	private String startDate;
	
	@Column(name = "start_time",length = 15)
	private String startTime;
	
	@Column(name = "Expected_date_completion",length = 15)
	private String complectionDate;
	
	@Column(name = "safety_Precautions",length = 500)
	private String safetyPrecaution;
	
	@Column(name = "protective_Equipment",length = 500)
	private String ProactiveEque;
	
	@Column(name = "work_permit_status",length = 5)
	private int workPermitStatus;
	
	@Column(name = "ehs_reg_date",length = 20)
	private String regDate;
	
	@Column(name = "ehs_reg_time",length = 20)
	private String regTime;
	
	@Column(name = "ehs_txt_comment")
	private String userComment;
	
	@Column(name = "ehs_attachment")
	private String ehsAttachment;
	
	@Column(name = "ehs_reg_by",length = 15)
	private long regBy;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	

	public String getNatureOfWork() {
		return natureOfWork;
	}

	public Plant getPlant() {
		return plant;
	}

	public void setPlant(Plant plant) {
		this.plant = plant;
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

	public int getWorkPermitStatus() {
		return workPermitStatus;
	}

	public void setWorkPermitStatus(int workPermitStatus) {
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

	public long getRegBy() {
		return regBy;
	}

	public void setRegBy(long regBy) {
		this.regBy = regBy;
	}
	public int getPlantId() {
		return plantId;
	}

	public void setPlantId(int plantId) {
		this.plantId = plantId;
	}

	public ContractorModel getContractorModel() {
		return contractorModel;
	}

	public void setContractorModel(ContractorModel contractorModel) {
		this.contractorModel = contractorModel;
	}

	public Collection<WorkMenModel> getWorkMenModel() {
		return workMenModelList;
	}

	public void setWorkMenModel(Collection<WorkMenModel> workMenModelList) {
		this.workMenModelList = workMenModelList;
	}

	public String getUserComment() {
		return userComment;
	}

	public void setUserComment(String userComment) {
		this.userComment = userComment;
	}

	public String getEhsAttachment() {
		return ehsAttachment;
	}

	public void setEhsAttachment(String ehsAttachment) {
		this.ehsAttachment = ehsAttachment;
	}

	public String getPartyType() {
		return partyType;
	}

	public void setPartyType(String partyType) {
		this.partyType = partyType;
	}

}
