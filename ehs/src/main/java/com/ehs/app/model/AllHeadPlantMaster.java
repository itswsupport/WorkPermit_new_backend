package com.ehs.app.model;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.ehs.app.login.model.Plant;
import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@Table(name="allhead_plant_master")
public class AllHeadPlantMaster implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="all_head_id")
	private long id;
	
	@Column(name="plant_id")
	private int plantId;
	@OneToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name = "plant_id", referencedColumnName = "plant_id" ,insertable = false, updatable = false )
	@JsonIgnore
	Plant plant; 
	
	@Column(name="plant_head_id")
	private int plantHeadId;
	

	@Column(name="plant_hr_id")
	private int plantHrId;
	
	@Column(name="plant_maint_head_id")
	private int plantMaintHeadId;
	
	@Column(name="safety_officer_coo")
	private int safetyOfficerCoo;
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Plant getPlant() {
		return plant;
	}

	public void setPlant(Plant plant) {
		this.plant = plant;
	}

	public int getPlantHeadId() {
		return plantHeadId;
	}

	public void setPlantHeadId(int plantHeadId) {
		this.plantHeadId = plantHeadId;
	}

	public int getPlant_Id() {
		return plantId;
	}

	public void setPlant_Id(int plantId) {
		this.plantId = plantId;
	}


	public int getPlantHrId() {
		return plantHrId;
	}

	public void setPlantHrId(int plantHrId) {
		this.plantHrId = plantHrId;
	}

	public int getPlantMaintHeadId() {
		return plantMaintHeadId;
	}

	public void setPlantMaintHeadId(int plantMaintHeadId) {
		this.plantMaintHeadId = plantMaintHeadId;
	}

	public int getSafetyOfficerCoo() {
		return safetyOfficerCoo;
	}

	public void setSafetyOfficerCoo(int safetyOfficerCoo) {
		this.safetyOfficerCoo = safetyOfficerCoo;
	}


	
}
