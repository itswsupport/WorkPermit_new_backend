package com.ehs.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * A role in new_ehs_role. Ids 1-6 are fixed (see EhsConstants.INewRoleConstants); Settings >
 * Role Master adds more (next id) and switches roles Active (1) / Inactive (0).
 */
@Entity
@Table(name = "new_ehs_role")
public class NewEhsRole {

	@Id
	@Column(name = "id")
	private Long id;

	@Column(name = "role")
	private String role;

	@Column(name = "description")
	private String description;

	@Column(name = "status")
	private int status;

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
}
