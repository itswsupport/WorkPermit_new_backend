package com.ehs.app.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.NewLoginAccess;
import com.ehs.app.model.WorkPermitAccess;
import org.springframework.dao.DataIntegrityViolationException;
import com.ehs.app.service.IWorkPermitSettingService;
@CrossOrigin(origins="*", allowedHeaders="*")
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
			logRefusal(e);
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
			logRefusal(e);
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
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}
		
		//fetch the list of Companies (db_all_master.company_mst)
		@GetMapping(value = EhsConstants.IMappingConstants.COMPANY + EhsConstants.IMappingConstants.LIST)
		public ResponseEntity<BaseResponseBO> companyList() {
			try {
				Object companyList = workPermitSettingService.getCompanyList();
				return getResponseModel(companyList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//fetch the list of Plants with their Company (db_all_master.plant_mst)
		@GetMapping(value = EhsConstants.IMappingConstants.PLANT_MASTER + EhsConstants.IMappingConstants.LIST)
		public ResponseEntity<BaseResponseBO> plantMasterList() {
			try {
				Object plantList = workPermitSettingService.getPlantMasterList();
				return getResponseModel(plantList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//fetch the roles of new_ehs_role
		@GetMapping(value = EhsConstants.IMappingConstants.NEW_ROLE + EhsConstants.IMappingConstants.LIST)
		public ResponseEntity<BaseResponseBO> newRoleList() {
			try {
				return getResponseModel(workPermitSettingService.getNewRoleList(), IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//Role Master: every role of new_ehs_role, Active and Inactive
		@GetMapping(value = EhsConstants.IMappingConstants.NEW_ROLE + "/all")
		public ResponseEntity<BaseResponseBO> allNewRoleList() {
			try {
				return getResponseModel(workPermitSettingService.getAllNewRoleList(), IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//add a role: role, description
		@PostMapping(value = EhsConstants.IMappingConstants.NEW_ROLE + EhsConstants.IMappingConstants.SAVE)
		public ResponseEntity<BaseResponseBO> saveNewRole(@RequestParam("role") String role,
				@RequestParam(value = "description", required = false) String description) {
			try {
				workPermitSettingService.saveNewRole(role, description);
				return getResponseModel(null, IResponseCode.SUCCESS, "Role Added Successfully.", null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (DataIntegrityViolationException e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.EXISTING_ENTITY, "This role already exists.", null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//edit a role: id, role, description (status is changed by /status)
		@PutMapping(value = EhsConstants.IMappingConstants.NEW_ROLE + "/update")
		public ResponseEntity<BaseResponseBO> updateNewRole(@RequestParam("id") long id, @RequestParam("role") String role,
				@RequestParam(value = "description", required = false) String description) {
			try {
				workPermitSettingService.updateNewRole(id, role, description);
				return getResponseModel(null, IResponseCode.SUCCESS, "Role Updated Successfully.", null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (DataIntegrityViolationException e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.EXISTING_ENTITY, "This role already exists.", null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//delete a role: id. Sets status -1; the row is kept but no longer listed
		@PutMapping(value = EhsConstants.IMappingConstants.NEW_ROLE + "/delete")
		public ResponseEntity<BaseResponseBO> deleteNewRole(@RequestParam("id") long id) {
			try {
				workPermitSettingService.deleteNewRole(id);
				return getResponseModel(null, IResponseCode.SUCCESS, "Role Deleted Successfully.", null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//switch a role Active (status=1) or Inactive (status=0): id, status
		@PutMapping(value = EhsConstants.IMappingConstants.NEW_ROLE + "/status")
		public ResponseEntity<BaseResponseBO> setNewRoleStatus(@RequestParam("id") long id, @RequestParam("status") int status) {
			try {
				workPermitSettingService.setNewRoleStatus(id, status);
				return getResponseModel(status, IResponseCode.SUCCESS,
						status == 1 ? "Role Activated Successfully." : "Role Deactivated Successfully.", null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//fetch every row of new_ehs_login_access
		@GetMapping(value = EhsConstants.IMappingConstants.NEW_LOGIN_ACCESS + EhsConstants.IMappingConstants.LIST)
		public ResponseEntity<BaseResponseBO> newLoginAccessList() {
			try {
				return getResponseModel(workPermitSettingService.getNewLoginAccessList(), IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//give an employee access (one row): plantCode=1001,1002 roleId=1,2 (one value or a comma list), empCode, regBy
		@PostMapping(value = EhsConstants.IMappingConstants.NEW_LOGIN_ACCESS + EhsConstants.IMappingConstants.SAVE)
		public ResponseEntity<BaseResponseBO> saveNewLoginAccess(@ModelAttribute("newLoginAccess") NewLoginAccess access) {
			try {
				workPermitSettingService.saveNewLoginAccess(access);
				return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.LOGIN_ACCESS_ADDED_SUCCESSFULLY, null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (DataIntegrityViolationException e) {
				// The table's own unique keys: same person twice, or a 2nd plant head / safety officer.
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.EXISTING_ENTITY, IResponseMessage.ACCESS_ALREADY_EXISTS, null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//give an employee access (one row): plantCodes=1001,1002 roleIds=1,2 empCode, regBy
		@PostMapping(value = EhsConstants.IMappingConstants.NEW_LOGIN_ACCESS + "/save_multiple")
		public ResponseEntity<BaseResponseBO> saveNewLoginAccessMultiple(@RequestParam("plantCodes") java.util.List<Long> plantCodes,
				@RequestParam("roleIds") java.util.List<Long> roleIds, @RequestParam("empCode") Long empCode,
				@RequestParam(value = "regBy", required = false) Long regBy) {
			try {
				int saved = workPermitSettingService.saveNewLoginAccessMultiple(plantCodes, roleIds, empCode, regBy);
				return getResponseModel(saved, IResponseCode.SUCCESS,
						"Login Access Added Successfully (" + saved + (saved == 1 ? " plant)." : " plants)."), null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (DataIntegrityViolationException e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.EXISTING_ENTITY, IResponseMessage.ACCESS_ALREADY_EXISTS, null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//edit an employee's row: id, plantCode=1001,1002 roleId=1,2 (one value or a comma list), empCode, regBy
		@PutMapping(value = EhsConstants.IMappingConstants.NEW_LOGIN_ACCESS + EhsConstants.IMappingConstants.UPDATE)
		public ResponseEntity<BaseResponseBO> updateNewLoginAccess(@ModelAttribute("newLoginAccessEdit") NewLoginAccess access) {
			try {
				workPermitSettingService.updateNewLoginAccess(access);
				return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.lOGINACCESS_UPDATED_SUCCESSFULLY, null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (DataIntegrityViolationException e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.EXISTING_ENTITY, IResponseMessage.ACCESS_ALREADY_EXISTS, null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//edit an employee's row: id, plantCodes=1001,1002 roleIds=1,2 empCode, regBy
		@PutMapping(value = EhsConstants.IMappingConstants.NEW_LOGIN_ACCESS + "/update_multiple")
		public ResponseEntity<BaseResponseBO> updateNewLoginAccessMultiple(@RequestParam("id") Long id,
				@RequestParam("plantCodes") java.util.List<Long> plantCodes, @RequestParam("roleIds") java.util.List<Long> roleIds,
				@RequestParam("empCode") Long empCode, @RequestParam(value = "regBy", required = false) Long regBy) {
			try {
				int saved = workPermitSettingService.updateNewLoginAccessMultiple(id, plantCodes, roleIds, empCode, regBy);
				return getResponseModel(saved, IResponseCode.SUCCESS,
						"Login Access Updated Successfully (" + saved + (saved == 1 ? " plant)." : " plants)."), null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (DataIntegrityViolationException e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.EXISTING_ENTITY, IResponseMessage.ACCESS_ALREADY_EXISTS, null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		//switch a row Active (status=1) or Inactive (status=0): id, status
		@PutMapping(value = EhsConstants.IMappingConstants.NEW_LOGIN_ACCESS + "/status")
		public ResponseEntity<BaseResponseBO> setNewLoginAccessStatus(@RequestParam("id") long id, @RequestParam("status") int status) {
			try {
				workPermitSettingService.setNewLoginAccessStatus(id, status);
				return getResponseModel(status, IResponseCode.SUCCESS,
						status == 1 ? "Login Access Activated Successfully." : "Login Access Deactivated Successfully.", null);
			} catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (DataIntegrityViolationException e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.EXISTING_ENTITY, IResponseMessage.ACCESS_ALREADY_EXISTS, null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}

		@PutMapping(value = EhsConstants.IMappingConstants.NEW_LOGIN_ACCESS + EhsConstants.IMappingConstants.DELETE)
		public ResponseEntity<BaseResponseBO> deleteNewLoginAccess(@RequestParam("id") long id) {
			try {
				workPermitSettingService.deleteNewLoginAccess(id);
				return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.lOGINACCESS_DELETED_SUCCESSFULLY, null);
			} catch (ApplicationException e) {
				logRefusal(e);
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
					logRefusal(e);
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
				logRefusal(e);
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
				logRefusal(e);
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
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}
}
