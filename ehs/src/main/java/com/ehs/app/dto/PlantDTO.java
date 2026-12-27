package com.ehs.app.dto;

/** The plant fields shown on the lists. */
public class PlantDTO {

	private final Long plantId;
	private final String plantName;
	private final String plantCode;
	private final String plantInfo;

	public PlantDTO(Long plantId, String plantName, String plantCode, String plantInfo) {
		this.plantId = plantId;
		this.plantName = plantName;
		this.plantCode = plantCode;
		this.plantInfo = plantInfo;
	}

	public Long getPlantId() {
		return plantId;
	}

	public String getPlantName() {
		return plantName;
	}

	public String getPlantCode() {
		return plantCode;
	}

	public String getPlantInfo() {
		return plantInfo;
	}
}
