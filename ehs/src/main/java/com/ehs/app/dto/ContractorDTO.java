package com.ehs.app.dto;

/** One contractor of a permit. */
public class ContractorDTO {

	private final long workPermitId;
	private final long contractorId;
	private final String contractorName;
	private final String contactNo;
	private final String contractorEmail;

	public ContractorDTO(long workPermitId, long contractorId, String contractorName, String contactNo,
			String contractorEmail) {
		this.workPermitId = workPermitId;
		this.contractorId = contractorId;
		this.contractorName = contractorName;
		this.contactNo = contactNo;
		this.contractorEmail = contractorEmail;
	}

	public long getWorkPermitId() {
		return workPermitId;
	}

	public long getContractorId() {
		return contractorId;
	}

	public String getContractorName() {
		return contractorName;
	}

	public String getContactNo() {
		return contactNo;
	}

	public String getContractorEmail() {
		return contractorEmail;
	}
}
