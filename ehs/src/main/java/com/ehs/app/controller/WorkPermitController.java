package com.ehs.app.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.service.IWorkPermitService;

@RestController
public class WorkPermitController extends BaseController
{
	@Autowired
	IWorkPermitService  workPermitservice;
	
	/**
	 * 
	 * @param Insert work details 
	 * @return
	 */
	@PostMapping(value = EhsConstants.IMappingConstants.WORKPERMIT + EhsConstants.IMappingConstants.SAVE)
	public ResponseEntity<BaseResponseBO> insertWorkPermit(@ModelAttribute("workpermitRequest") WorkPermitModel workPermit,
	@RequestParam("workmenName") int workmenName,
	@RequestParam("workmenInsuranceNo") long workmenInsuranceNo)
	 { 
		try {
			workPermitservice.insertWorkDetails(workPermit,workmenName,workmenInsuranceNo);
				return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.INSERT_ADD_SUCCESSFULLY,null);	   
			} 
		catch (ApplicationException e) {
				e.printStackTrace();
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			 
		}catch(Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}		
	}
	
	/**
	 * 
	 * @param Update Work details
	 * @return
	 */
//	@PutMapping(value = EhsConstants.IMappingConstants.WORKPERMIT + EhsConstants.IMappingConstants.UPDATE)
//	public ResponseEntity<BaseResponseBO> updateWork(@ModelAttribute("workPermitfetch") WorkPermitModel workPermit) {
//		try {
//			workPermitservice.updateWorkDetails(workPermit);
//			return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORKDETAILS_UPDATED_SUCCESSFULLY, null);
//		} catch (ApplicationException e) {
//			e.printStackTrace();
//			return getResponseModel(null, e.getCode(), e.getMessage(), null);
//		} catch (Exception e) {
//			e.printStackTrace();
//			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
//		}
//	}
//	/**
//	 * List Contractor Details
//	 * @return
//	 */
//	@GetMapping(value = PtsConstants.IMappingConstants.WORKPERMIT)
//	public ResponseEntity<BaseResponseBO>fetchworkDetails(@RequestParam("work_id") long id) {
//		WorkPermitModel workPermit = null;	
//		try {
//			workPermit = workPermitservice.getWorkPermitDetails(id);	          
//			return getResponseModel(workPermit, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
//		
//		} catch (ApplicationException e) {
//			e.printStackTrace();
//			return getResponseModel(null, e.getCode(), e.getMessage(), null);
//		} catch (Exception e) {
//			e.printStackTrace();
//			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
//		}
//	}
}
