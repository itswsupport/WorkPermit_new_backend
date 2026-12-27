package com.ehs.app.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * One row of a permit list. The names match the JSON of WorkPermitModel; the workmen are left
 * out because only the details page shows them.
 */
public class WorkPermitListDTO {

	private final long id;
	private final String natureOfWork;
	private final Integer plantId;
	private final PlantDTO plant;
	private final String startDate;
	private final String startTime;
	private final String complectionDate;
	private final Integer workPermitStatus;
	private final String regDate;
	private final String regTime;
	private final Long regBy;
	private final List<ContractorDTO> contractorModelList = new ArrayList<>();

	/** Used by the queries in EhsDao: the order of the arguments must match them. */
	public WorkPermitListDTO(long id, String natureOfWork, Integer plantId, String startDate, String startTime,
			String complectionDate, Integer workPermitStatus, String regDate, String regTime, Long regBy,
			Long plantMstId, String plantName, String plantCode, String plantInfo) {
		this.id = id;
		this.natureOfWork = natureOfWork;
		this.plantId = plantId;
		this.startDate = startDate;
		this.startTime = startTime;
		this.complectionDate = complectionDate;
		this.workPermitStatus = workPermitStatus;
		this.regDate = regDate;
		this.regTime = regTime;
		this.regBy = regBy;
		this.plant = plantMstId == null ? null : new PlantDTO(plantMstId, plantName, plantCode, plantInfo);
	}

	public long getId() {
		return id;
	}

	public String getNatureOfWork() {
		return natureOfWork;
	}

	public Integer getPlantId() {
		return plantId;
	}

	public PlantDTO getPlant() {
		return plant;
	}

	public String getStartDate() {
		return startDate;
	}

	public String getStartTime() {
		return startTime;
	}

	public String getComplectionDate() {
		return complectionDate;
	}

	public Integer getWorkPermitStatus() {
		return workPermitStatus;
	}

	public String getRegDate() {
		return regDate;
	}

	public String getRegTime() {
		return regTime;
	}

	public Long getRegBy() {
		return regBy;
	}

	public List<ContractorDTO> getContractorModelList() {
		return contractorModelList;
	}
}
