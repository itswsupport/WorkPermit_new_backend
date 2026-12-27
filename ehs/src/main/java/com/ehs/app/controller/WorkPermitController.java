package com.ehs.app.controller;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ehs.app.basecontroller.BaseController;
import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.dto.WorkPermitListDTO;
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

	@Autowired
	com.ehs.app.service.PlantApproverService plantApproverService;

	@Autowired
	com.ehs.app.service.ActionAttachmentService actionAttachmentService;
	
	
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
				logRefusal(e);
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
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			//fetch the list of plant
			@GetMapping(value = EhsConstants.IMappingConstants.PLANT + EhsConstants.IMappingConstants.LIST)
			// Optional emp_code (permit form): only the plants where that employee has the USER role.
			// Without it, every plant as before.
			public ResponseEntity<BaseResponseBO> plantList(@RequestParam(value = "emp_code", required = false) Long empCode) {
				Object plantList = null;
				try {
					plantList = empCode == null ? workPermitservice.getPlantList() : workPermitservice.getUserPlantList(empCode);
					return getResponseModel(plantList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);

				} catch (ApplicationException e) {
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}

			// Warnings for the request form when a plant is picked: plantId (db_ems.plant_mst).
			// response = [] when the plant head and safety officer are both assigned, otherwise e.g.
			// ["Plant Head is not assigned for plant 1001 (...). Please raise a ticket for the same."]
			@GetMapping(value = EhsConstants.IMappingConstants.PLANT + "/approver_check")
			public ResponseEntity<BaseResponseBO> plantApproverCheck(@RequestParam("plantId") long plantId) {
				try {
					return getResponseModel(plantApproverService.missingApprovers(plantId), IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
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
					logRefusal(e);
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
					logRefusal(e);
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
			// emp_code given (Viewer dashboard): ADMIN SETTINGS sees every plant, VIEWER only their plants.
			// Without emp_code: every plant, as before.
			public ResponseEntity<BaseResponseBO> pendingList(@RequestParam("status") int status,
					@RequestParam(value = "emp_code", required = false) Long empCode) {
				Object pendingAdminRequestList = null;
				try {
					pendingAdminRequestList = empCode == null
							? workPermitservice.getAdminPendingRequestList(status)
							: workPermitservice.getViewerPermitList(status, empCode);
					return getResponseModel(pendingAdminRequestList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					logRefusal(e);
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
					logRefusal(e);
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
					logRefusal(e);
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
						logRefusal(e);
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
					logRefusal(e);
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
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			//Upload other file
			//Author:AB 2024-8-20
			@PostMapping(value = EhsConstants.IMappingConstants.WORK_PERMIT + EhsConstants.IMappingConstants.UPLOAD + EhsConstants.IMappingConstants.FILE)
			@ResponseBody
			public ResponseEntity<BaseResponseBO> uploadWorkPermitFile(WorkPermitModel workPermitModel,
					@RequestParam(value="otherfile" , required = false) MultipartFile AttachmentFile) throws ApplicationException, IOException {
				try {
					    workPermitservice.uploadWorkPermitFile(AttachmentFile,workPermitModel);
						return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORK_PERMIT_FILE_UPLOAD_SUCCESSFULLY,null);	   
					}
				catch (ApplicationException e) {
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				}catch(Exception e) {
						e.printStackTrace();
						return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
					}		
			}
			//Delete the costing quotation file
			//Author:AB 2024-8-20
			@GetMapping(value = EhsConstants.IMappingConstants.WORK_PERMIT + EhsConstants.IMappingConstants.FILE + EhsConstants.IMappingConstants.DELETE)
			public ResponseEntity<BaseResponseBO> deleteWorkPermitFileData(@RequestParam("workPermitId") long workPermitId) {
				try {
					workPermitservice.deleteWorkPermitFileData(workPermitId);	          
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORK_PERMIT_FILE_DELETED_SUCCESSFULLY, null);
						
				} catch (ApplicationException e) {
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			/**
			 * SALES PRICE QUOTAION  download
			 * 2023-5-13
			 * @return
			 */
			@GetMapping(value = "/ehsFileDownload/file")
			public ResponseEntity<Object> fileDownloadForCosting(@RequestParam("file_name") String file_name,@RequestParam("file_path") String file_path) throws ApplicationException, Exception{
				try {
		            String filePath = file_path;
		            File file = new File(filePath);
		            InputStreamResource resource = new InputStreamResource(new FileInputStream(filePath));
		            String extension=file_name.substring(file_name.lastIndexOf("."));
		            if(extension.equals(".pdf")) {
		            	return ResponseEntity.ok()
		    	            	.contentLength(file.length())
		    			        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getName() + "\"")
		    			        .contentType(MediaType.parseMediaType("application/pdf"))
		    			        .body(resource);
		            }else {
		            	return ResponseEntity.ok()
		    	            	.contentLength(file.length())
		    			        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
		    			        .body(resource);
		            }
				}catch(Exception ex) {
					ex.getMessage();
				}
				return null;
			}	
			
			/**
			 * Attachment next to the comment (max 10 MB), sent right after Approve / Reject,
			 * Re-Submit or Close was saved: work_id, emp_code (who acted), file.
			 */
			@PostMapping(value = EhsConstants.IMappingConstants.WORK_PERMIT + "/action_attachment")
			public ResponseEntity<BaseResponseBO> uploadActionAttachment(@RequestParam("work_id") long workId,
					@RequestParam("emp_code") long empCode, @RequestParam("file") MultipartFile file) {
				try {
					actionAttachmentService.attach(workId, empCode, file);
					return getResponseModel(null, IResponseCode.SUCCESS, "Attachment uploaded successfully.", null);
				} catch (ApplicationException e) {
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}

			/**
			 * Opens the attachment of a history row by its id: in the browser (View) or, with
			 * download=true, as a file to save. 404 when there is none.
			 */
			@GetMapping(value = EhsConstants.IMappingConstants.WORK_PERMIT + "/action_attachment")
			public ResponseEntity<Object> openActionAttachment(@RequestParam("id") long actionId,
					@RequestParam(value = "download", required = false, defaultValue = "false") boolean download) {
				try {
					java.nio.file.Path path = actionAttachmentService.fileOf(actionId);
					String type = java.nio.file.Files.probeContentType(path);
					String name = path.getFileName().toString().replace("\"", "");
					return ResponseEntity.ok()
							.contentLength(java.nio.file.Files.size(path))
							.contentType(MediaType.parseMediaType(type == null ? "application/octet-stream" : type))
							.header(HttpHeaders.CONTENT_DISPOSITION, (download ? "attachment" : "inline") + "; filename=\"" + name + "\"")
							.body(new InputStreamResource(java.nio.file.Files.newInputStream(path)));
				} catch (ApplicationException e) {
					logRefusal(e);
					return ResponseEntity.status(404).contentType(MediaType.TEXT_PLAIN).body(e.getMessage());
				} catch (Exception e) {
					e.printStackTrace();
					return ResponseEntity.status(500).contentType(MediaType.TEXT_PLAIN).body("Could not open the attachment.");
				}
			}

			//update the work permit add comment and update the status
			//Author:AB 2024-8-22
			@PutMapping(value = EhsConstants.IMappingConstants.WORK_PERMIT + EhsConstants.IMappingConstants.UPDATE)
			public ResponseEntity<BaseResponseBO> updateWorkPermitData(@RequestParam("workPermitId") long workPermitId,WorkPermitModel workPermitmodel) {
				try {
					workPermitservice.updateWorkPermitData(workPermitId,workPermitmodel);	          
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.WORK_PERMIT_CLOSER_SUCCESSFULLY, null);
						
				} catch (ApplicationException e) {
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			//Work permit mail send automatically 
			//Author:AB 2024-8-26
//			@GetMapping(value = EhsConstants.IMappingConstants.WORK_PERMIT + EhsConstants.IMappingConstants.MAIL)
			@Scheduled(cron="00 58 06 * * *",zone="Asia/Calcutta")
			public ResponseEntity<BaseResponseBO> workPermitMailSend() {
				
				try {
					 workPermitservice.workPermitMailSend();          
					return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				
				} catch (ApplicationException e) {
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
			
			@PostMapping(value = EhsConstants.IMappingConstants.WORKPERMIT + EhsConstants.IMappingConstants.UPDATE)
			public ResponseEntity<BaseResponseBO> updateWorkPermit(WorkPermitModel workPermit,
					@RequestParam("ContactNo") String ContactNo,
					@RequestParam("contractorName") String contractorName,
					@RequestParam("contractorEmail") String contractorEmail,
					@RequestParam("comment") String comment,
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
					
					workPermitservice.updateWorkPermit(workPermit,ContactNo,contractorName,contractorEmail,comment,array1,array2,array3,array4,array5,array6,array7,array8);
						return getResponseModel(null, IResponseCode.SUCCESS, IResponseMessage.INSERT_ADD_SUCCESSFULLY,null);	   
					} 
				catch (ApplicationException e) {
						logRefusal(e);
						return getResponseModel(null, e.getCode(), e.getMessage(), null);
					 
				}catch(Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}		
			}
			
			@GetMapping(value = EhsConstants.IMappingConstants.SECURITY_REQUEST + EhsConstants.IMappingConstants.LIST)
			public ResponseEntity<BaseResponseBO> securityWorkPermitReqList(@RequestParam("plant_code") String plant_code, @RequestParam("status") int status, @RequestParam("monthName") String monthName) {
				List<WorkPermitListDTO> securityRequestList = null;	
				try {
					securityRequestList = workPermitservice.securityWorkPermitReqList(status, plant_code);	          
					return getResponseModel(securityRequestList, IResponseCode.SUCCESS, IResponseMessage.SUCCESS, null);
				} catch (ApplicationException e) {
					logRefusal(e);
					return getResponseModel(null, e.getCode(), e.getMessage(), null);
				} catch (Exception e) {
					e.printStackTrace();
					return getResponseModel(null, IResponseCode.SERVER_ERROR, IResponseMessage.SERVER_ERROR, null);
				}
			}
}
