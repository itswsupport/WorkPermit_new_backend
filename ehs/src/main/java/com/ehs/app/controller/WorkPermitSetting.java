package com.ehs.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.WorkPermitAccess;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.service.IWorkPermitSettingService;

@RestController
public class WorkPermitSetting extends BaseController{

	@Autowired
	IWorkPermitSettingService workPermitSettingService;
	
	@GetMapping(value = EhsConstants.IMappingConstants.WORKPERMITACCESS + EhsConstants.IMappingConstants.LIST)
	public ResponseEntity<BaseResponseBO> workPermitAccessList() {
		Object workPermitAccessList = null;	
		try {
			workPermitAccessList = workPermitSettingService.getWorkPermitAccessList();	          
			return getResponseModel(workPermitAccessList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
		
		} catch (ApplicationException e) {
			e.printStackTrace();
			return getResponseModel(null, e.getCode(), e.getMessage(), null);
		} catch (Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}
	}
	
	//fetch the list of Employee List
	@GetMapping(value = EhsConstants.IMappingConstants.EMP + EhsConstants.IMappingConstants.LIST)
	public ResponseEntity<BaseResponseBO> empList() {
		Object empList = null;	
		try {
			empList = workPermitSettingService.getEmployeeList();	          
			return getResponseModel(empList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
		
		} catch (ApplicationException e) {
			e.printStackTrace();
			return getResponseModel(null, e.getCode(), e.getMessage(), null);
		} catch (Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}
	}
	//fetch the list of Role List
		@GetMapping(value = EhsConstants.IMappingConstants.ROLES + EhsConstants.IMappingConstants.LIST)
		public ResponseEntity<BaseResponseBO> empRolesList() {
			Object empRolesList = null;	
			try {
				empRolesList = workPermitSettingService.getRolesList();	          
				return getResponseModel(empRolesList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			
			} catch (ApplicationException e) {
				e.printStackTrace();
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}
		
		@PostMapping(value = EhsConstants.IMappingConstants.WORKPERMITACCESS + EhsConstants.IMappingConstants.SAVE)
		public ResponseEntity<BaseResponseBO> insertLoginAccess(@ModelAttribute("addLoginAccessForm") WorkPermitAccess workPermitAccess)		
		 { 
			try {
				
				workPermitSettingService.insertWorkPermitLoginAccess(workPermitAccess);
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.LOGIN_ACCESS_ADDED_SUCCESSFULLY,null);	   
				} 
			catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				 
			}catch(Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}		
		}
		
		@GetMapping(value = EhsConstants.IMappingConstants.LOGINACCESSBYID)
		public ResponseEntity<BaseResponseBO> fetchLoginAccessById(@RequestParam("id") long id) {
			Object fetchLoginAccessById = null;	
			try {
				fetchLoginAccessById = workPermitSettingService.fetchLoginAccessById(id);	          
				return getResponseModel(fetchLoginAccessById, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			
			} catch (ApplicationException e) {
				e.printStackTrace();
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}
		

		@PutMapping(value = EhsConstants.IMappingConstants.WORKPERMITACCESS + EhsConstants.IMappingConstants.DELETE)
		public ResponseEntity<BaseResponseBO> deleteReportingLevel(@RequestParam("id") long id) {
			try {
				workPermitSettingService.deleteReportingLevel(id);
				return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.REPORTING_DELETED_SUCCESSFULLY, null);
			} catch (ApplicationException e) {
				e.printStackTrace();
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}
		
		@PutMapping(value = EhsConstants.IMappingConstants.WORKPERMITACCESS + EhsConstants.IMappingConstants.UPDATE)
		public ResponseEntity<BaseResponseBO> updateLoginAccess (@ModelAttribute("companyInsert") WorkPermitAccess workPermitAccess) {
			try {
				workPermitSettingService.updateLoginAccess(workPermitAccess);
				return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.LOGIN_ACCESS_UPDATED_SUCCESSFULLY, null);
			} catch (ApplicationException e) {
				e.printStackTrace();
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}
}
