package com.ehs.app.login.service;


import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.User;


public interface UserService extends UserDetailsService {
	
	/**
	 * Find user by username
	 * @param username
	 * @return
	 */
	    Optional<User> findByUsername(String username);
	 /**
	  * Find user By Email
	  * @param email
	  * @return
	  */	
	    Optional<User> findByEmail(String email);
	    /**
	     * Logout method
	     * @param username
	     */
	    String checkLogout(String username) throws ApplicationException;
		
	    Object getEmployeeName(long emp_code) throws ApplicationException,Exception;
	    
		User findById(long id) throws ApplicationException,Exception;

}
