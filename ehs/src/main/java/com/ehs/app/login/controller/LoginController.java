package com.ehs.app.login.controller;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.LoginUser;
import com.ehs.app.login.service.UserService;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
/**
 * 
 * @author Vishnu
 *
 */

@Controller
public class LoginController extends BaseController{
	
	  @Autowired
	  private UserService userService;
	  
	  @Autowired
	  LoginUser loginUser;
	  
	  org.slf4j.Logger logger = LoggerFactory.getLogger(LoginController.class);
	  
	  /**
	   * login API
	   * @param emp_code
	   * @param model
	   * @return login user data (LoginUser)
	   * @throws ApplicationException
	   */
	  
	  @GetMapping(value = EhsConstants.IMappingConstants.LOGIN)
		public ResponseEntity<BaseResponseBO> login(@RequestParam("emp_code") long emp_code) throws ApplicationException {
	    	System.out.println("LOGIN LOADED"+emp_code);
	    	LoginUser loginUser = new LoginUser();	    
			try {
				
				loginUser = (LoginUser) userService.loadUserByUsername(String.valueOf(emp_code));
				if(loginUser.getPassword()==null || !loginUser.getPassword().equals(EhsConstants.ISecurityConstants.PASSWORD)) {
					System.out.println("if invalid user");
					throw new UsernameNotFoundException("Invalid username or password");
				}  
				return getResponseModel(loginUser, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);

			} catch (Exception e) {
				e.printStackTrace();
				logger.error(e.toString());
				return getResponseModel(null, IResponseCode.UNAUTHORIZED, IResponseMessage.UNAUTHORIZED_USER,null);
			}
	    }		
	  /**
		 * Logout API
		 * @return
		 */
		@GetMapping(value = EhsConstants.IMappingConstants.LOGOUT)
		public ResponseEntity<?> logout(@RequestParam("global_emp_code") long emp_code) {
			try {
				 System.out.println("in logout controller "+ emp_code);
			     if(loginUser.getUsername() != null && !loginUser.getUsername().isEmpty()) {
				 userService.checkLogout(loginUser.getUsername());
			    
				 return getResponseModel(null,IResponseCode.SUCCESS, IResponseMessage.LOGGEDOUT_SUCCESSFULLY,null);
			     }else
			     return getResponseModel(null,IResponseCode.SUCCESS, IResponseMessage.ALREADY_LOGGEDOUT,null);
			} catch (ApplicationException e) {
				e.printStackTrace();
				return getResponseModel(null,e.getCode(), e.getMessage(), null);
			}
		}
}
