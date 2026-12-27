package com.ehs.app.login.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.*;
import com.ehs.app.login.model.User;
import com.ehs.app.login.repository.*;
import com.ehs.app.constants.EhsConstants.INewRoleConstants;
import com.ehs.app.model.NewEhsRole;
import com.ehs.app.model.NewLoginAccess;
import com.ehs.app.repository.NewEhsRoleRepository;
import com.ehs.app.repository.NewLoginAccessRepository;


@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private  UserRepository userRepository;
	
	//@Autowired
   // private  RoleRepository roleRepository;
	
	@Autowired 
	LoginUser loginUser;
	
	@Autowired
	private NewLoginAccessRepository newLoginAccessRepository;

	@Autowired
	private NewEhsRoleRepository newEhsRoleRepository;

	@Override
	public LoginUser loadUserByUsername(String emp_code) throws UsernameNotFoundException 
	{
		Optional<User> user =  userRepository.findByEmployeeCode(Long.parseLong(emp_code));
		 if (user.isPresent()){
			 LoginUser loginUser = new LoginUser();
			 loginUser.setUsername(String.valueOf(user.get().getEmployeeCode()));
			 loginUser.setPassword(user.get().getEmployeePassword());
			 loginUser.setUserFname(user.get().getEmployeeFname());
			 loginUser.setUserLname(user.get().getEmployeeLname());
			 loginUser.setDepartment(user.get().getDept());
			 loginUser.setDesignation(user.get().getDesignation());
			 loginUser.setPlant(user.get().getPlant());
			 // Roles come from new_ehs_login_access, highest first (by new_ehs_role id).
			 // Nobody listed there may sign in (2026-12-27): rolesOf refuses with NoLoginAccessException.
			 List<String> roles = rolesOf(user.get().getEmployeeCode());
			 List<Long> plantHeadOf = new ArrayList<>();
			 Set<Long> userPlants = new TreeSet<>();
			 for (NewLoginAccess access : newLoginAccessRepository.findByEmpCodeAndStatus(user.get().getEmployeeCode(), 1)) {
				 if (access.roleIdList().contains(INewRoleConstants.PLANT_HEAD)) {
					 plantHeadOf.addAll(access.plantCodeList());
				 }
				 if (access.roleIdList().contains(INewRoleConstants.USER_ROLE)) {
					 userPlants.addAll(access.plantCodeList());
				 }
			 }
			 loginUser.setUserPlants(new ArrayList<>(userPlants));
			 Collection<GrantedAuthority> authorities = new LinkedHashSet<>();
			 for (String role : roles) {
				 authorities.add(new SimpleGrantedAuthority(role));
			 }
			 loginUser.setAuthority(authorities);
			 loginUser.setRoles(roles);
			 loginUser.setPlantHeadOf(plantHeadOf);
			 return loginUser;
	        }else{
	            throw new UsernameNotFoundException(String.format("User not found"));
	        }
	}

	/**
	 * Fixed keys for the system roles, by id. The app picks menus by these, so Role Master
	 * can rename a role (ADMIN SETTINGS -> SETTING) without taking anyone's menus away.
	 */
	private static final java.util.Map<Long, String> SYSTEM_ROLE_KEYS = new java.util.HashMap<>();
	static {
		SYSTEM_ROLE_KEYS.put(INewRoleConstants.SUPER_ADMIN, "SUPER-ADMIN");
		SYSTEM_ROLE_KEYS.put(INewRoleConstants.ADMIN, "ADMIN");
		SYSTEM_ROLE_KEYS.put(INewRoleConstants.MD, "MD");
		SYSTEM_ROLE_KEYS.put(INewRoleConstants.PLANT_HEAD, "PLANT HEAD");
		SYSTEM_ROLE_KEYS.put(INewRoleConstants.SAFETY_OFFICER, "SAFETY OFFICER");
		SYSTEM_ROLE_KEYS.put(INewRoleConstants.USER_ROLE, INewRoleConstants.USER);
	}

	/** Login refused because the employee has no active Login Access (or none of its roles is Active). */
	public static class NoLoginAccessException extends UsernameNotFoundException {
		private static final long serialVersionUID = 1L;

		public NoLoginAccessException(String message) {
			super(message);
		}
	}

	public static final String NO_ACCESS_MESSAGE = "You do not have access to REPL WORKPERMIT.\n"
			+ "Please raise a ticket to get access.";

	/** The employee's roles from new_ehs_login_access, highest first. None = refused. */
	private List<String> rolesOf(long empCode) {
		Set<Long> roleIds = new TreeSet<>();
		for (NewLoginAccess access : newLoginAccessRepository.findByEmpCodeAndStatus(empCode, 1)) {
			roleIds.addAll(access.roleIdList());
		}
		List<String> roles = new ArrayList<>();
		if (!roleIds.isEmpty()) {
			for (NewEhsRole role : newEhsRoleRepository.findByStatusOrderByIdAsc(1)) {
				if (roleIds.contains(role.getId())) {
					// System roles by key; roles added in Role Master by their name.
					roles.add(SYSTEM_ROLE_KEYS.getOrDefault(role.getId(), role.getRole()));
				}
			}
		}
		if (roles.isEmpty()) {
			throw new NoLoginAccessException(NO_ACCESS_MESSAGE);
		}
		return roles;
	}

	@Override
	public Optional<User> findByUsername(String username) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<User> findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String checkLogout(String emp_code) throws ApplicationException {
		loginUser.setUsername("");
		loginUser.setPassword("");
		return "logged out successfully";
		
	}


	@Override
	public Object getEmployeeName(long emp_code) throws ApplicationException, Exception {
		Object empName = null;
		//empName = userRepository.findEmpNameByEmployeeCode(emp_code);
//		empName = reportingRepository.findHodNameByEmployeeCode(emp_code,1);
		return empName;
	}


	@Override
	public User findById(long emp_code) throws ApplicationException, Exception {
		Optional<User> user = userRepository.findByEmployeeCode(emp_code);
		return user.get();
	}


}
