package com.ehs.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One row of an approval list or of a permit's history. The names match the JSON of
 * WorkPermitAction. workPermitModel is filled for the approval lists only.
 */
public class WorkPermitActionDTO {

	private final long id;
	private final long ehsId;
	private final Long empCode;
	private final Long ehsActionAuthoId;
	private final Integer ehsLevelOf;
	private final Integer ehsAction;
	private final String ehsComment;
	private final String ehsActionDate;
	private final String ehsActionTime;
	private final EmployeeDTO user;
	private final EmployeeDTO ehsactionEmpCode;
	/** Name of the file attached with the comment (opened by row id), or null. Never the server path. */
	private final String attachmentName;

	public String getAttachmentName() {
		return attachmentName;
	}

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private WorkPermitListDTO workPermitModel;

	/** Used by the queries in EhsDao: the order of the arguments must match them. */
	public WorkPermitActionDTO(long id, long ehsId, Long empCode, Long ehsActionAuthoId, Integer ehsLevelOf,
			Integer ehsAction, String ehsComment, String ehsActionDate, String ehsActionTime,
			Long userId, Long userCode, String userFname, String userMname, String userLname,
			Long authoId, Long authoCode, String authoFname, String authoMname, String authoLname,
			String attachmentPath) {
		this.attachmentName = attachmentPath == null || attachmentPath.isEmpty() ? null
				: java.nio.file.Paths.get(attachmentPath).getFileName().toString();
		this.id = id;
		this.ehsId = ehsId;
		this.empCode = empCode;
		this.ehsActionAuthoId = ehsActionAuthoId;
		this.ehsLevelOf = ehsLevelOf;
		this.ehsAction = ehsAction;
		this.ehsComment = ehsComment;
		this.ehsActionDate = ehsActionDate;
		this.ehsActionTime = ehsActionTime;
		this.user = EmployeeDTO.of(userId, userCode, userFname, userMname, userLname);
		this.ehsactionEmpCode = EmployeeDTO.of(authoId, authoCode, authoFname, authoMname, authoLname);
	}

	public long getId() {
		return id;
	}

	public long getEhsId() {
		return ehsId;
	}

	public Long getEmpCode() {
		return empCode;
	}

	public Long getEhsActionAuthoId() {
		return ehsActionAuthoId;
	}

	public Integer getEhsLevelOf() {
		return ehsLevelOf;
	}

	public Integer getEhsAction() {
		return ehsAction;
	}

	public String getEhsComment() {
		return ehsComment;
	}

	public String getEhsActionDate() {
		return ehsActionDate;
	}

	public String getEhsActionTime() {
		return ehsActionTime;
	}

	public EmployeeDTO getUser() {
		return user;
	}

	public EmployeeDTO getEhsactionEmpCode() {
		return ehsactionEmpCode;
	}

	public WorkPermitListDTO getWorkPermitModel() {
		return workPermitModel;
	}

	public void setWorkPermitModel(WorkPermitListDTO workPermitModel) {
		this.workPermitModel = workPermitModel;
	}
}
