package com.ehs.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="ehs_basic_detail")

public class BasicDetailModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="basic_id")
	private long id;
	
	
	@Column(name = "ehs_effective_date",length = 15)
	private String effDate;

	@Column(name = "ehs_document_ref_no",length = 20)
	private String docRefNo;

	@Column(name = "ehs_revision_no",length = 20)
	private String revisionNo;
	
	@Column(name = "ehs_Frequency",length = 20)
	private String frequency;
	
	@Column(name = "ehs_ref_no",length = 20)
	private String refNo;
	
	@Column(name = "basicdetailsts",length = 10)
	private long basicdetailsts;

	public long getBasicdetailsts() {
		return basicdetailsts;
	}

	public void setBasicdetailsts(long basicdetailsts) {
		this.basicdetailsts = basicdetailsts;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getEffDate() {
		return effDate;
	}

	public void setEffDate(String effDate) {
		this.effDate = effDate;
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
	
	

}
