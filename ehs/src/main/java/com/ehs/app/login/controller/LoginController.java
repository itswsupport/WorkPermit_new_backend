package com.ehs.app.login.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.LoginUser;
import com.ehs.app.login.service.UserService;
import com.ehs.app.login.service.UserServiceImpl;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
/**
 * 
 * @author Vishnu
 *
 */
@CrossOrigin(origins="*", allowedHeaders="*")

//@CrossOrigin(origins = "http://localhost:8080")   //for old Project

//@CrossOrigin(origins = "http://localhost:3000")


@Controller
public class LoginController extends BaseController{

	  @Autowired
	  private UserService userService;




	  @Autowired
	  LoginUser loginUser;
	  
	  /**
	   * login API
	   * @param emp_code
//	   * @param model
	   * @return login user data (LoginUser)
	   * @throws ApplicationException
	   */
	  
	  @GetMapping(value = EhsConstants.IMappingConstants.LOGIN)
		public ResponseEntity<BaseResponseBO> login(@RequestParam("emp_code") long emp_code,@RequestParam("emp_pass") String emp_pass) throws ApplicationException {
	    	LoginUser loginUser = new LoginUser();	    
			try {
				
				loginUser = (LoginUser) userService.loadUserByUsername(String.valueOf(emp_code));
//				boolean result = emp_pass.equals(loginUser.getPassword());
//				if(result==false) {
//					throw new UsernameNotFoundException("Invalid username or password");
//				}  
				return getResponseModel(loginUser, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);

			} catch (UserServiceImpl.NoLoginAccessException e) {
				// Known employee, but no active row in Settings > Login Access: the app shows a warning.
				org.slf4j.LoggerFactory.getLogger(getClass()).warn("Login refused for {}: no Login Access", emp_code);
				return getResponseModel(null, IResponseCode.NO_LOGIN_ACCESS, e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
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
