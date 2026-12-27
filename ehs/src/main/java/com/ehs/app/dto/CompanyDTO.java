package com.ehs.app.dto;

/** One company from db_all_master.company_mst (that table has one row per plant, so names repeat). */
public class CompanyDTO {

	private final String companyName;
	private final String companyShortName;

	public CompanyDTO(String companyName, String companyShortName) {
		this.companyName = companyName;
		this.companyShortName = companyShortName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public String getCompanyShortName() {
		return companyShortName;
	}
}
