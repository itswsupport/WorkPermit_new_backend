package com.ehs.app.login.service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.*;
import com.ehs.app.login.model.User;
import com.ehs.app.login.repository.*;
import com.ehs.app.repository.AllHeadPlantRepository;


@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private  UserRepository userRepository;
	
	//@Autowired
   // private  RoleRepository roleRepository;
	
	@Autowired 
	LoginUser loginUser;
	
	@Autowired
	private AllHeadPlantRepository allHeadPlantRepository;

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
			 Collection<GrantedAuthority> authorities = new java.util.HashSet<>();
			 if(user.get().getRoleList() == null || user.get().getRoleList().isEmpty())
			 {
				 boolean seftyOfficerFlag = allHeadPlantRepository.existsBySafetyOfficerCoo(Integer.parseInt(emp_code));
				 if(seftyOfficerFlag==true) {
					 authorities.add(new org.springframework.security.core.authority.SimpleGrantedAuthority("Sefty Officer"));
					 loginUser.setAuthority(authorities); 
				 }else {
					 authorities.add(new org.springframework.security.core.authority.SimpleGrantedAuthority("UNAUTHORISED"));
					 loginUser.setAuthority(authorities);
				 }
				 
			 }else {
				 for(Role role : user.get().getRoleList()){
						authorities.add(new org.springframework.security.core.authority.SimpleGrantedAuthority(role.getRole()));
					    loginUser.setAuthority(authorities);
					 }
			 }
			 
			 
			 
			 return loginUser;
	        }else{
	            throw new UsernameNotFoundException(String.format("User not found"));
	        }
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
