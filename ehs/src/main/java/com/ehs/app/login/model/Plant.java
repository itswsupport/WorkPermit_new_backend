package com.ehs.app.login.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.ehs.app.model.AllHeadPlantMaster;
/**
 * Plant master entity
 * @author Vishnu
 *
 */
@Entity
@Table(name="plant_mst")
public class Plant implements Serializable{	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="plant_id")
	private long plantId;
	

	@OneToOne(mappedBy = "plant")
	AllHeadPlantMaster allHeadPlantMaster;
	
	public AllHeadPlantMaster getAllHeadPlantMaster() {
		return allHeadPlantMaster;
	}

	public void setAllHeadPlantMaster(AllHeadPlantMaster allHeadPlantMaster) {
		this.allHeadPlantMaster = allHeadPlantMaster;
	}

	@Column(name="plant_name")
	String plantName;
	
	@Column(name="plant_code")
	String plantCode;
	
	@Column(name="plant_info")
	String plantInfo;
	
	@Column(name="status")
	int plantStatus;

	public long getPlantId() {
		return plantId;
	}

	public void setPlantId(long plantId) {
		this.plantId = plantId;
	}

	public String getPlantName() {
		return plantName;
	}

	public void setPlantName(String plantName) {
		this.plantName = plantName;
	}

	public String getPlantInfo() {
		return plantInfo;
	}

	public void setPlantInfo(String plantInfo) {
		this.plantInfo = plantInfo;
	}

	public int getPlantStatus() {
		return plantStatus;
	}

	public void setPlantStatus(int plantStatus) {
		this.plantStatus = plantStatus;
	}

	public String getPlantCode() {
		return plantCode;
	}

	public void setPlantCode(String plantCode) {
		this.plantCode = plantCode;
	}	
	
	
}
