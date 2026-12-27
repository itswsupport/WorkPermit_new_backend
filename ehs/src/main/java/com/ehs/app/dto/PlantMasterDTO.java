package com.ehs.app.dto;

/** One plant from db_all_master.plant_mst, with the company it belongs to. */
public class PlantMasterDTO {

	private final Long plantId;
	private final Long plantCode;
	private final String plantName;
	private final String companyName;
	private final String plantCity;
	private final String plantState;

	public PlantMasterDTO(Long plantId, Long plantCode, String plantName, String companyName,
			String plantCity, String plantState) {
		this.plantId = plantId;
		this.plantCode = plantCode;
		this.plantName = plantName;
		this.companyName = companyName;
		this.plantCity = plantCity;
		this.plantState = plantState;
	}

	public Long getPlantId() {
		return plantId;
	}

	public Long getPlantCode() {
		return plantCode;
	}

	public String getPlantName() {
		return plantName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public String getPlantCity() {
		return plantCity;
	}

	public String getPlantState() {
		return plantState;
	}
}
