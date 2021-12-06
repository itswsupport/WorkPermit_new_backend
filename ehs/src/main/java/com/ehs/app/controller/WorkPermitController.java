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
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.BasicDetailModel;
import com.ehs.app.model.WorkMenModel;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.service.IWorkPermitService;

@CrossOrigin(origins="*", allowedHeaders="*")
@RestController
public class WorkPermitController extends BaseController
{
	@Autowired
	IWorkPermitService  workPermitservice;
	
	
	/**
	 * Vaishali Magar
	 * @param Insert work details 
	 * @return
	 */
	@PostMapping(value = EhsConstants.IMappingConstants.WORKPERMIT + EhsConstants.IMappingConstants.SAVE)
	public ResponseEntity<BaseResponseBO> insertWorkPermit(@ModelAttribute("workpermitRequest") WorkPermitModel workPermit,
			@RequestParam("ContactNo") String ContactNo,
			@RequestParam("contractorName") String contractorName,
			@RequestParam("contractorEmail") String contractorEmail,
			@RequestParam("array1[]") List<String> array1,
			@RequestParam("array2[]") List<String> array2,
			@RequestParam("array3[]") List<String> array3,
			@RequestParam("array4[]") List<String> array4,
			@RequestParam("array5[]") List<String> array5,
			@RequestParam("array6[]") List<String> array6,
			@RequestParam("array7[]") List<String> array7,
			@RequestParam("array8[]") List<String> array8)
	
	 { 
		try {
			
			workPermitservice.insertWorkDetails(workPermit,ContactNo,contractorName,contractorEmail,array1,array2,array3,array4,array5,array6,array7,array8);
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
	 * 
	 */
			@GetMapping(value = EhsConstants.IMappingConstants.BASICDETAIL + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> basicDetailList() {
				BasicDetailModel basicDetailList = null;	
				try {
					basicDetailList = workPermitservice.getBasicDetails();          
					return getResponseModel(basicDetailList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			//fetch the list of plant
			@GetMapping(value = EhsConstants.IMappingConstants.PLANT + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> plantList() {
				Object plantList = null;	
				try {
					plantList = workPermitservice.getPlantList();	          
					return getResponseModel(plantList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			//Fetch work details
			//Vaishali Magar 12/09/2021
			@GetMapping(value = EhsConstants.IMappingConstants.WORKPERMITDETAILS)
			public ResponseEntity<BaseResponseBO> fetchworkDetails(@RequestParam("work_id") long work_id) {
				WorkPermitModel fetchWorkDetailList = null;	
				try {
					fetchWorkDetailList = workPermitservice.fetchworkDetails(work_id);          
					return getResponseModel(fetchWorkDetailList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			/**
			 * Fetch pending List
			 * @param emp_code
			 * @param status
			 * @return
			 */
			
			@GetMapping(value = EhsConstants.IMappingConstants.USER_PENDING_REQUEST + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> pendingList(@RequestParam("emp_code") long emp_code, @RequestParam("status") int status) {
				Object pendingRequestList = null;	
				try {
					pendingRequestList = workPermitservice.getUserPendingRequestList(status, emp_code);	          
					return getResponseModel(pendingRequestList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			/**Vaishali Magar
			 * Fetch Admin pending List
			 * @param status
			 * @return
			 */
			
			@GetMapping(value = EhsConstants.IMappingConstants.Admin_PENDING_REQUEST + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> pendingList(@RequestParam("status") int status) {
				Object pendingAdminRequestList = null;	
				try {
					pendingAdminRequestList = workPermitservice.getAdminPendingRequestList(status);	          
					return getResponseModel(pendingAdminRequestList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			/**Vaishali Magar
			 * Fetch Admin Approve List
			 * @param status
			 * @return
			 */
			
			@GetMapping(value = EhsConstants.IMappingConstants.Admin_APPROVE_REQUEST + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> approveList(@RequestParam("status") int status) {
				Object approveAdminRequestList = null;	
				try {
					approveAdminRequestList = workPermitservice.getAdminApproveRequestList(status);	          
					return getResponseModel(approveAdminRequestList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			/**Vaishali Magar
			 * Fetch Admin Reject List
			 * @param status
			 * @return
			 */
			
			@GetMapping(value = EhsConstants.IMappingConstants.Admin_REJECT_REQUEST + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> rejectList(@RequestParam("status") int status) {
				Object rejectAdminRequestList = null;	
				try {
					rejectAdminRequestList = workPermitservice.getAdminRejectRequestList(status);	          
					return getResponseModel(rejectAdminRequestList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			@PostMapping(value = EhsConstants.IMappingConstants.WORKERATTENDANCE + EhsConstants.IMappingConstants.UPDATE)
			public ResponseEntity<BaseResponseBO> upadateWorkerAttendance(@ModelAttribute("workpermitApprove") WorkMenModel workMenModel)
			
			 { 
				try {
						workPermitservice.updateWorkMenAttedance(workMenModel);
						return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.ATTENDANCE_UPDATE_SUCCESSFULLY,null);	   
					} 
				catch (ApplicationException e) {
						e.printStackTrace();
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					 
				}catch(Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}		
			}
			
			@GetMapping(value = EhsConstants.IMappingConstants.WORKERATTENDANCE + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> workMenAttendanceList(@RequestParam("id") long id) {
				WorkMenModel workMenModel = null;	
				try {
					workMenModel = workPermitservice.fetchWorkMenAttendanceById(id);          
					return getResponseModel(workMenModel, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			@GetMapping(value = EhsConstants.IMappingConstants.PIA_CHART_COUNT)
			public ResponseEntity<BaseResponseBO> piaChartCount(@RequestParam("emp_code") long emp_code) {
				Object piaChartCount = null;	
				try {
					piaChartCount = workPermitservice.getPiaChartCount(emp_code);	          
					return getResponseModel(piaChartCount, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					e.printStackTrace();
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			
			
}
