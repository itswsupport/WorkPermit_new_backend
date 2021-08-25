package com.ehs.app.model;

import javax.persistence.*;

@Entity
@Table(name="plant_mst")
public class PlantModel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="plant_id ")
	private long plantId;
	
	@Column(name = "plant_code ",length = 100)
	private String plantCode;
	
	@Column(name = "plant_name",length = 50)
	private String plantName;
	
	@Column(name = "plant_address",length = 50)
	private String plantAddr;
	
	public String getPlantCode() {
		return plantCode;
	}

	public void setPlantCode(String plantCode) {
		this.plantCode = plantCode;
	}

	public String getPlantName() {
		return plantName;
	}

	public void setPlantName(String plantName) {
		this.plantName = plantName;
	}

	public String getPlantAddr() {
		return plantAddr;
	}

	public void setPlantAddr(String plantAddr) {
		this.plantAddr = plantAddr;
	}

	public String getPlantCity() {
		return plantCity;
	}

	public void setPlantCity(String plantCity) {
		this.plantCity = plantCity;
	}

	public String getPlantHr() {
		return plantHr;
	}

	public void setPlantHr(String plantHr) {
		this.plantHr = plantHr;
	}

	@Column(name = "plant_city",length = 50)
	private String plantCity;
	
	@Column(name = "plant_hr",length = 50)
	private String plantHr;

	public long getPlantId() {
		return plantId;
	}

	public void setPlantId(long plantId) {
		this.plantId = plantId;
	}
}
