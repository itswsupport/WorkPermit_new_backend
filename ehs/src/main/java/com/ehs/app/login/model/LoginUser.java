package com.ehs.app.login.model;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.ehs.app.model.AllHeadPlantMaster;

/**
 * Logged in user bean/model class
 * @author Vishnu
 * 
 */

@Component
public final class LoginUser implements UserDetails {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private long user_id;
	private String username;
	private String password;
	private String userFname;
	private String userMname;
	private String userLname;
	private String token;
	private Designation designation;
	private Department department;
	private Plant plant;
	private Role role;
	private int authorityLevel;
	private long category_id;
	private boolean isReportingAuthority;	 
	private int authorityStatus;
	private Collection<? extends GrantedAuthority> authority;
	/** Role keys from new_ehs_login_access, highest first (never empty: no role = no login). */
	private List<String> roles;
	/** Plant codes this employee is PLANT HEAD of. */
	private List<Long> plantHeadOf;

	public LoginUser() {

	}

	public List<String> getRoles() {
		return roles;
	}

	public void setRoles(List<String> roles) {
		this.roles = roles;
	}

	public List<Long> getPlantHeadOf() {
		return plantHeadOf;
	}

	public void setPlantHeadOf(List<Long> plantHeadOf) {
		this.plantHeadOf = plantHeadOf;
	}

	/** Plant codes this employee may raise work permits for (USER role, id 6). */
	private List<Long> userPlants;

	public List<Long> getUserPlants() {
		return userPlants;
	}

	public void setUserPlants(List<Long> userPlants) {
		this.userPlants = userPlants;
	}

	public int getAuthorityStatus() {
		return authorityStatus;
	}

	public void setAuthorityStatus(int authorityStatus) {
		this.authorityStatus = authorityStatus;
	}

	public boolean isReportingAuthority() {
		return isReportingAuthority;
	}

	public void setReportingAuthority(boolean isReportingAuthority) {
		this.isReportingAuthority = isReportingAuthority;
	}

	public int getAuthorityLevel() {
		return authorityLevel;
	}

	public void setAuthorityLevel(int authorityLevel) {
		this.authorityLevel = authorityLevel;
	}

	public long getCategory_id() {
		return category_id;
	}

	public void setCategory_id(long category_id) {
		this.category_id = category_id;
	}

	public long getUser_id() {
		return user_id;
	}

	public void setUser_id(long l) {
		this.user_id = l;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String string) {
		this.username = string;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
    
	
	public String getUserFname() {
		return userFname;
	}

	public void setUserFname(String userFname) {
		this.userFname = userFname;
	}

	public String getUserMname() {
		return userMname;
	}

	public void setUserMname(String userMname) {
		this.userMname = userMname;
	}

	public String getUserLname() {
		return userLname;
	}

	public void setUserLname(String userLname) {
		this.userLname = userLname;
	}
  
	
	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Designation getDesignation() {
		return designation;
	}

	public void setDesignation(Designation designation) {
		this.designation = designation;
	}


	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Collection<? extends GrantedAuthority> getAuthority() {
		return authority;
	}

	public void setAuthority(Collection<? extends GrantedAuthority> authority) {
		this.authority = authority;
	}
	
	

	public Plant getPlant() {
		return plant;
	}

	public void setPlant(Plant plant) {
		this.plant = plant;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return authority;
	}

	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return false;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}


}
