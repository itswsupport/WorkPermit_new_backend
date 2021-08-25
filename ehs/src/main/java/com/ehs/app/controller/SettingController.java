package com.ehs.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.SettingModel;
import com.ehs.app.service.ISettingService;

@Controller
public class SettingController  extends BaseController
{
	@Autowired
	ISettingService settingService;
	@PostMapping(value = EhsConstants.IMappingConstants.SETTING + EhsConstants.IMappingConstants.SAVE)
	public ResponseEntity<BaseResponseBO> insertWorkPermit(@ModelAttribute("addSetting") SettingModel setting ) {
		try {
			settingService.insertRepotingLevelDetails(setting);
			return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.INSERT_SUCCESSFULLY,null);	   
			} 
		catch (ApplicationException e) {
			e.printStackTrace();
			return getResponseModel(null, e.getCode(), e.getMessage(), null);
			 
		}catch(Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}		
	}

	//fetch the list of plant
		@GetMapping(value = EhsConstants.IMappingConstants.PLANT + EhsConstants.IMappingConstants.LIST)
		public ResponseEntity<BaseResponseBO> plantList() {
			Object plantList = null;	
			try {
				plantList = settingService.getPlantList();	          
				return getResponseModel(plantList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
			
			} catch (ApplicationException e) {
				e.printStackTrace();
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			} catch (Exception e) {
				e.printStackTrace();
				return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
			}
		}
		//fetch the list of Department
				@GetMapping(value = EhsConstants.IMappingConstants.DEPT + EhsConstants.IMappingConstants.LIST)
				public ResponseEntity<BaseResponseBO> deptList() {
					Object deptList = null;	
					try {
						deptList = settingService.getDeptList();	          
						return getResponseModel(deptList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
					
					} catch (ApplicationException e) {
						e.printStackTrace();
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					} catch (Exception e) {
						e.printStackTrace();
						return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
					}
				}
				/**
				 * List of all position
				 * @return
				 */
				@GetMapping(value = EhsConstants.IMappingConstants.SETTING + EhsConstants.IMappingConstants.LIST)
				public ResponseEntity<BaseResponseBO> positionList() {
					Object empList = null;	
					try {
						empList = settingService.allEmpList();	          
						return getResponseModel(empList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
					
					} catch (ApplicationException e) {
						e.printStackTrace();
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					} catch (Exception e) {
						e.printStackTrace();
						return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
					}
				}
				//fetch the list of Employee
				@GetMapping(value = EhsConstants.IMappingConstants.EMPLOYEE + EhsConstants.IMappingConstants.LIST)
				public ResponseEntity<BaseResponseBO> employeeList() {
					Object employeeList = null;	
					try {
						employeeList = settingService.getEmployeeList();	          
						return getResponseModel(employeeList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
					
					} catch (ApplicationException e) {
						e.printStackTrace();
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					} catch (Exception e) {
						e.printStackTrace();
						return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
					}
				}
				/**
				 * fetch reporting level Details
				 * @return
				 */
				@GetMapping(value = EhsConstants.IMappingConstants.SETTING)
				public ResponseEntity<BaseResponseBO>fetchPositionDetails(@RequestParam("id") long id) 
				{
					SettingModel positionList = null;	
					try {
						positionList = settingService.getReportingLevelById(id);	          
						return getResponseModel(positionList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
					
					} catch (ApplicationException e) {
						e.printStackTrace();
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					} catch (Exception e) {
						e.printStackTrace();
						return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
					}
				}
				/**
				 * 
				 * @param Update Work details
				 * @return
				 */
				@PutMapping(value = EhsConstants.IMappingConstants.SETTING + EhsConstants.IMappingConstants.UPDATE)
				public ResponseEntity<BaseResponseBO> updateWork(@ModelAttribute("updateSetting") SettingModel setting) 
				{
					try {
						//System.out.println(setting.getPositionTitle());
						settingService.updateReportingLevelDetails(setting);
						return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.REPORTINGlEVEL_UPDATED_SUCCESSFULLY, null);
					} catch (ApplicationException e) {
						e.printStackTrace();
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					} catch (Exception e) {
						e.printStackTrace();
						return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
					}
				}
				//delete Position
				@PutMapping(value = EhsConstants.IMappingConstants.SETTING + EhsConstants.IMappingConstants.DELETE)
				public ResponseEntity<BaseResponseBO> deletePosition(@RequestParam("id") long id) {
					try {
						settingService.deleteReportingLevelById(id);
						return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
					} catch (ApplicationException e) {
						e.printStackTrace();
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					} catch (Exception e) {
						e.printStackTrace();
						return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
					}
				}
}
