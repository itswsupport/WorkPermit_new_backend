package com.ehs.app.model;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.ehs.app.login.model.User;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name="ehs_action_grid")
public class WorkPermitAction implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private long id;
	
	@Column(name = "ehs_work_permit_id")
	private long ehsId;
	@ManyToOne()
	@JoinColumn(name = "ehs_work_permit_id" , referencedColumnName = "ehs_workPermit_id" ,nullable=false,insertable = false,updatable = false)
	WorkPermitModel workPermitModel; 
	
	
	@Column(name = "emp_code")
	private long empCode;
	@ManyToOne()
	@JoinColumn(name="emp_code", referencedColumnName ="emp_code",insertable = false, updatable = false)
	User user;

	
	@Column(name = "ehs_action_autho")
	private long ehsActionAuthoId;
	@ManyToOne()
	@JoinColumn(name="ehs_action_autho", referencedColumnName ="emp_code",insertable = false, updatable = false)
	User ehsactionEmpCode;
	
	@Column(name = "ehs_level_of")
	private int ehsLevelOf;
	
	@Column(name = "ehs_action")
	private int ehsAction;
	
	@Column(name = "ehs_comment",columnDefinition = "TEXT")
	private String ehsComment;
	
	@Column(name = "ehs_action_date", length=50)
	private String ehsActionDate;
	
	@Column(name = "ehs_action_time", length=50)
	private String ehsActionTime;

	/**
	 * Server path of the file attached next to the comment of this step (max 10 MB), or null.
	 * Never sent to the browser; the screen gets only the file name (getAttachmentName) and
	 * opens it through /work_permit/action_attachment?id=.
	 */
	@JsonIgnore
	@Column(name = "ehs_attachment", length = 500)
	private String ehsAttachment;

	@JsonIgnore
	public String getEhsAttachment() {
		return ehsAttachment;
	}

	public void setEhsAttachment(String ehsAttachment) {
		this.ehsAttachment = ehsAttachment;
	}

	/** The attached file's name for the Approval History, or null when nothing is attached. */
	public String getAttachmentName() {
		if (ehsAttachment == null || ehsAttachment.isEmpty()) {
			return null;
		}
		return java.nio.file.Paths.get(ehsAttachment).getFileName().toString();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getEhsId() {
		return ehsId;
	}

	public void setEhsId(long ehsId) {
		this.ehsId = ehsId;
	}

	public WorkPermitModel getWorkPermitModel() {
		return workPermitModel;
	}

	public void setWorkPermitModel(WorkPermitModel workPermitModel) {
		this.workPermitModel = workPermitModel;
	}

	public long getEmpCode() {
		return empCode;
	}

	public void setEmpCode(long empCode) {
		this.empCode = empCode;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public long getEhsActionAuthoId() {
		return ehsActionAuthoId;
	}

	public void setEhsActionAuthoId(long ehsActionAuthoId) {
		this.ehsActionAuthoId = ehsActionAuthoId;
	}

	public User getEhsactionEmpCode() {
		return ehsactionEmpCode;
	}

	public void setEhsactionEmpCode(User ehsactionEmpCode) {
		this.ehsactionEmpCode = ehsactionEmpCode;
	}

	public int getEhsLevelOf() {
		return ehsLevelOf;
	}

	public void setEhsLevelOf(int ehsLevelOf) {
		this.ehsLevelOf = ehsLevelOf;
	}

	public int getEhsAction() {
		return ehsAction;
	}

	public void setEhsAction(int ehsAction) {
		this.ehsAction = ehsAction;
	}

	public String getEhsComment() {
		return ehsComment;
	}

	public void setEhsComment(String ehsComment) {
		this.ehsComment = ehsComment;
	}

	public String getEhsActionDate() {
		return ehsActionDate;
	}

	public void setEhsActionDate(String ehsActionDate) {
		this.ehsActionDate = ehsActionDate;
	}

	public String getEhsActionTime() {
		return ehsActionTime;
	}

	public void setEhsActionTime(String ehsActionTime) {
		this.ehsActionTime = ehsActionTime;
	}

}
