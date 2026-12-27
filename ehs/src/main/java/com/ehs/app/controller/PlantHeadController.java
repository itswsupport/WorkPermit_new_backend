package com.ehs.app.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.dto.WorkPermitActionDTO;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.service.IPlantHeadService;
@CrossOrigin(origins="*", allowedHeaders="*")
@RestController
public class PlantHeadController extends BaseController {

	@Autowired
	IPlantHeadService plantHeadService;
	
	@GetMapping(value = EhsConstants.IMappingConstants.PLANTHEADPENDING + EhsConstants.IMappingConstants.LIST)
	public ResponseEntity<BaseResponseBO> plantHeadPending(@RequestParam("ehs_action") int ehs_action , 
			@RequestParam("ehs_action_autho") long ehs_action_autho,@RequestParam("ehs_autho_level") long ehs_autho_level) {
		List<WorkPermitActionDTO> pendingRequestList = null;
		try {
			pendingRequestList = plantHeadService.getPlantHeadPendingList(ehs_action,ehs_action_autho,ehs_autho_level);	          
			return getResponseModel(pendingRequestList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
		
		} catch (ApplicationException e) {
			logRefusal(e);
			return getResponseModel(null, e.getCode(), e.getMessage(), null);
		} catch (Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}
	}
	
	
	@GetMapping(value = EhsConstants.IMappingConstants.WORKHISTORY)
	public ResponseEntity<BaseResponseBO> fetchworkPermitHistory(@RequestParam("work_id") long work_id) {
		Object workPermitHistory = null;	
		try {
			workPermitHistory = plantHeadService.fetchworkPermitHistory(work_id);	          
			return getResponseModel(workPermitHistory, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
		
		} catch (ApplicationException e) {
			logRefusal(e);
			return getResponseModel(null, e.getCode(), e.getMessage(), null);
		} catch (Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}
	}
	
	@PostMapping(value = EhsConstants.IMappingConstants.PLANTHEADACTION)
	public ResponseEntity<BaseResponseBO> updatePlantHeadAction(@ModelAttribute("plantHeadReq") WorkPermitAction workPermitAction)
	
	 { 
		try {
				plantHeadService.updatePlantHeadAction(workPermitAction);
				if(workPermitAction.getEhsAction()==1)
				{
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORKPERMIT_REQUEST_APPROVE_SUCCESSFULLY,null);
				}
				else
				{
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORKPERMIT_REQUEST_REJECT_SUCCESSFULLY,null);
				}
			} 
		catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			 
		}catch(Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}		
	}
	
	@PostMapping(value = EhsConstants.IMappingConstants.SEFTYOFFICERACTION)
	public ResponseEntity<BaseResponseBO> updateSeftyOfficerAction(WorkPermitAction workPermitAction)
	
	 { 
		try {
				plantHeadService.updateSeftyOfficerAction(workPermitAction);
				if(workPermitAction.getEhsAction()==1)
				{
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORKPERMIT_REQUEST_APPROVE_SUCCESSFULLY,null);
				}
				else
				{
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORKPERMIT_REQUEST_REJECT_SUCCESSFULLY,null);
				}
			} 
		catch (ApplicationException e) {
				logRefusal(e);
				return getResponseModel(null, e.getCode(), e.getMessage(), null);
			 
		}catch(Exception e) {
			e.printStackTrace();
			return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
		}		
	}
}
