package com.ehs.app.service;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ehs.app.baseservice.BaseService;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.dao.EhsDao;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.Plant;
import com.ehs.app.login.model.User;
import com.ehs.app.login.repository.PlantRepository;
import com.ehs.app.login.repository.UserRepository;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.AllHeadPlantMaster;
import com.ehs.app.model.BasicDetailModel;
import com.ehs.app.model.ContractorModel;
import com.ehs.app.model.WorkMenModel;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.repository.AllHeadPlantRepository;
import com.ehs.app.repository.BasicDetailsRepository;
import com.ehs.app.repository.ContractorDetailsRepository;
import com.ehs.app.repository.WorkActionRepository;
import com.ehs.app.repository.WorkMenRepository;
import com.ehs.app.repository.WorkPermitRepository;
@EnableAsync
@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class WorkPermitImpl extends BaseService implements IWorkPermitService
{
	@Autowired
	WorkPermitRepository workRepository;
	@Autowired
	PlantRepository plantRepository;
	@Autowired
	BasicDetailsRepository basicDetailsRepository;
	@Autowired
	ContractorDetailsRepository contractorDetailsRepository;
	@Autowired
	WorkActionRepository workActionRepository;
	@Autowired
	AllHeadPlantRepository allHeadPlantRepository;
	@Autowired
	WorkMenRepository workMenRepository;
	
	@Autowired
	MailService mailService;
	
	@Autowired
	EhsDao ehsDao;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
    private JavaMailSender emailSender;

	@Override
	public void insertWorkDetails(WorkPermitModel workPermit, String contactNo, String contractorName, String contractorEmail,List<String> array1,List<String> array2,List<String> array3,List<String> array4,List<String> array5,List<String> array6,List<String> array7,List<String> array8) throws ApplicationException, Exception
	{
		AllHeadPlantMaster allHeadPlantMaster = allHeadPlantRepository.findByPlantId(workPermit.getPlantId());

		if(allHeadPlantMaster!=null)
		{
			WorkPermitModel workPer = workRepository.save(workPermit);

			ContractorModel contractorModel = new ContractorModel();
			contractorModel.setContactNo(contactNo);
			contractorModel.setContractorEmail(contractorEmail);
			contractorModel.setContractorName(contractorName);
			contractorModel.setRegDate(workPermit.getRegDate());
			contractorModel.setRegTime(workPermit.getRegTime());
			contractorModel.setWorkPermitId(workPer.getId());
			contractorDetailsRepository.save(contractorModel);
		
			WorkPermitAction actionUser = new WorkPermitAction();
			actionUser.setEhsId(workPer.getId());
			actionUser.setEhsLevelOf(0);	
			actionUser.setEmpCode(workPer.getRegBy());
			actionUser.setEhsActionAuthoId(workPer.getRegBy());
			actionUser.setEhsAction(3);
			actionUser.setEhsActionDate(workPer.getRegDate());
			actionUser.setEhsActionTime(workPer.getRegTime());
			workActionRepository.save(actionUser);	
			
			WorkPermitAction action = new WorkPermitAction();
			action.setEhsId(workPer.getId());
			action.setEmpCode(workPer.getRegBy());
			action.setEhsLevelOf(1);			
			action.setEhsActionAuthoId(allHeadPlantMaster.getPlantHeadId());
			action.setEhsAction(0);
			action.setEhsActionDate(workPer.getRegDate());
			action.setEhsActionTime(workPer.getRegTime());
			workActionRepository.save(action);	
			
		
			if(array1.get(0)!="")
			{
				WorkMenModel workMenModel1 = new WorkMenModel();
				workMenModel1.setWorkmenName(array1.get(0));
				workMenModel1.setWorkmenInsuranceNo(array1.get(1));
				workMenModel1.setWorkPermitID(workPer.getId());
				workMenModel1.setRegDate(workPermit.getRegDate());
				workMenModel1.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel1);
			}
			if(array2.get(0)!="")
			{
				WorkMenModel workMenModel2 = new WorkMenModel();
				workMenModel2.setWorkmenName(array2.get(0));
				workMenModel2.setWorkmenInsuranceNo(array2.get(1));
				workMenModel2.setWorkPermitID(workPer.getId());
				workMenModel2.setRegDate(workPermit.getRegDate());
				workMenModel2.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel2);
			}
			
			if(array3.get(0)!="")
			{
				WorkMenModel workMenModel3 = new WorkMenModel();
				workMenModel3.setWorkmenName(array3.get(0));
				workMenModel3.setWorkmenInsuranceNo(array3.get(1));
				workMenModel3.setWorkPermitID(workPer.getId());
				workMenModel3.setRegDate(workPermit.getRegDate());
				workMenModel3.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel3);
			}
			
			if(array4.get(0)!="")
			{
				WorkMenModel workMenModel4 = new WorkMenModel();
				workMenModel4.setWorkmenName(array4.get(0));
				workMenModel4.setWorkmenInsuranceNo(array4.get(1));
				workMenModel4.setWorkPermitID(workPer.getId());
				workMenModel4.setRegDate(workPermit.getRegDate());
				workMenModel4.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel4);
			}
			
			if(array5.get(0)!="")
			{
				WorkMenModel workMenModel5 = new WorkMenModel();
				workMenModel5.setWorkmenName(array5.get(0));
				workMenModel5.setWorkmenInsuranceNo(array5.get(1));
				workMenModel5.setWorkPermitID(workPer.getId());
				workMenModel5.setRegDate(workPermit.getRegDate());
				workMenModel5.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel5);
			}
			
			if(array6.get(0)!="")
			{
				WorkMenModel workMenModel6 = new WorkMenModel();
				workMenModel6.setWorkmenName(array6.get(0));
				workMenModel6.setWorkmenInsuranceNo(array6.get(1));
				workMenModel6.setWorkPermitID(workPer.getId());
				workMenModel6.setRegDate(workPermit.getRegDate());
				workMenModel6.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel6);
			}
			
			if(array7.get(0)!="")
			{
				WorkMenModel workMenModel7 = new WorkMenModel();
				workMenModel7.setWorkmenName(array7.get(0));
				workMenModel7.setWorkmenInsuranceNo(array7.get(1));
				workMenModel7.setWorkPermitID(workPer.getId());
				workMenModel7.setRegDate(workPermit.getRegDate());
				workMenModel7.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel7);
			}
			
			if(array8.get(0)!="")
			{
				WorkMenModel workMenModel8 = new WorkMenModel();
				workMenModel8.setWorkmenName(array8.get(0));
				workMenModel8.setWorkmenInsuranceNo(array8.get(1));
				workMenModel8.setWorkPermitID(workPer.getId());
				workMenModel8.setRegDate(workPermit.getRegDate());
				workMenModel8.setRegTime(workPermit.getRegTime());
				workMenRepository.save(workMenModel8);
			}
			
			/**
			 * Fetch Employee details
			 */
			Optional<User> fetchEmpDetails = userRepository.findByEmployeeCode(workPermit.getRegBy());
			String EmpName=fetchEmpDetails.get().getEmployeeFname()+" "+fetchEmpDetails.get().getEmployeeLname();
			
			/**
			 * Fetch Contractor  Details
			 */
			Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findByWorkPermitId(workPermit.getId());
			String contractornm=fetchContractorDetails.get().getContractorName();
			
			/**
			 * Fetch Plant Hr Details
			 */
			Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getPlantHeadId());
			String plantHrEmail=fetchPlantHeadEmail.get().getEmployeeEmail();
			
			//Mail to user 
			
			String toUser = plantHrEmail;
			String ccUser = null;
			String[] emailIdsUser = {};
			String msgBodyUser = "<div><p>Dear Sir / Ma'am,</p> "
							+ "<p>The new work permit request generated by "+EmpName+" and pending at your login please take neccessary action.</p>"
							+ "<p>Work permit details are as below :</p>"
							+ "<ol>"
							+ "<li><b>Nature of work </b>: "+workPermit.getNatureOfWork()+"</li>"
							+ "<li><b>Start date & Time </b>: "+workPermit.getStartDate()+"	"+workPermit.getStartTime()+"</li>"
							+ "<li><b>Expected Date Of Completion</b>: "+workPermit.getComplectionDate()+"</li>"
							+ "<li><b>Contractor Name</b>: "+contractornm+"</li>"
							+ "</ol>"
							+ "<p>Kindly visit ( <a href='https://www.rucha.co.in/portal'>https://www.rucha.co.in/portal</a> ).</p>"
							+ "<p><b>Yours Sincerely</b><br>"+EmpName+"</p></div>";
	  		String msgSubjectUser = "New Work Permit Request Generated By "+EmpName;
	  		mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
	  		
		}
		else {
			throw new ApplicationException(IResponseCode.PLANT_HEAD_NOT_SET, IResponseMessage.PLANT_HEAD_NOT_SET);	
		}
		
	}
	/**
	 * fetch all plant list
	 *
	 */
	@Override
	public Object getPlantList() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Object plantList = null;
		plantList = plantRepository.findAll();
		if(plantList != null) {
			return plantList;
		}
		return null;
	}
	/**
	 * fetch basic details
	 */
	@Override
	public BasicDetailModel getBasicDetails() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		
		Optional<BasicDetailModel> basicDetailList = basicDetailsRepository.findByBasicdetailsts(1);
		return basicDetailList.get();
	}
	@Override
	public WorkPermitModel fetchworkDetails(long work_id) throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Optional<WorkPermitModel> fetchWorkDetailList = workRepository.findById(work_id);
		return fetchWorkDetailList.get();
	}
	@Override
	public Object getUserPendingRequestList(int status, long emp_code) throws ApplicationException, Exception {
		Object pendingtReqList = null;
		pendingtReqList = ehsDao.getPendingRequestList(status, emp_code);
		if (pendingtReqList != null) {			
			return pendingtReqList;
		}
		return null;
	}
	@Override
	public Object getAdminPendingRequestList(int status) throws ApplicationException, Exception {
		Object pendingReqList = null;
		pendingReqList =  workRepository.findByWorkPermitStatusOrderByIdDesc(status);
		if(pendingReqList != null) {
			return pendingReqList;
		}
		return null;
	}
	@Override
	public Object getAdminApproveRequestList(int status) throws ApplicationException, Exception {
		Object approveReqList = null;
		approveReqList =  workRepository.findByWorkPermitStatusOrderByIdDesc(status);
		if(approveReqList != null) {
			return approveReqList;
		}
		return null;
	}
	@Override
	public Object getAdminRejectRequestList(int status) throws ApplicationException, Exception {
		Object rejectReqList = null;
		rejectReqList =  workRepository.findByWorkPermitStatusOrderByIdDesc(status);
		if(rejectReqList != null) {
			return rejectReqList;
		}
		return null;
	}
	@Override
	public void updateWorkMenAttedance(WorkMenModel workMenModel) throws ApplicationException, Exception {
		Optional<WorkMenModel> updateWorkerAttendance = workMenRepository.findById(workMenModel.getId());
		updateWorkerAttendance.get().setDay1(workMenModel.getDay1());
		updateWorkerAttendance.get().setDay2(workMenModel.getDay2());
		updateWorkerAttendance.get().setDay3(workMenModel.getDay3());
		updateWorkerAttendance.get().setDay4(workMenModel.getDay4());
		updateWorkerAttendance.get().setDay5(workMenModel.getDay5());
		updateWorkerAttendance.get().setDay6(workMenModel.getDay6());
		updateWorkerAttendance.get().setDay7(workMenModel.getDay7());
		updateWorkerAttendance.get().setWorkmenInsuranceNo(workMenModel.getWorkmenInsuranceNo());
		updateWorkerAttendance.get().setWorkmenName(workMenModel.getWorkmenName());
		workMenRepository.save(updateWorkerAttendance.get());
	}
	@Override
	public WorkMenModel fetchWorkMenAttendanceById(long id) throws ApplicationException, Exception {
		Optional<WorkMenModel> workMenAttendance = workMenRepository.findById(id);
		return workMenAttendance.get();
	}
	
	@Override
	public Object getPiaChartCount(long emp_code) throws ApplicationException, Exception {
		List<WorkPermitModel> piaChartCountList = (List<WorkPermitModel>) workRepository.findByRegBy(emp_code);
		return piaChartCountList;
	}
	@Override
	public void deleteWorkPermitFileData(long workPermitId) throws ApplicationException, Exception {
		Optional<WorkPermitModel>workPermitExist=workRepository.findById(workPermitId);
		Path workPermitFilePath = Paths.get(workPermitExist.get().getEhsAttachment());
		Files.delete(workPermitFilePath);
		workPermitExist.get().setEhsAttachment(null);
		workRepository.save(workPermitExist.get());		
	}
	@Override
	public void uploadWorkPermitFile(MultipartFile attachmentFile, WorkPermitModel workPermitModel)
			throws ApplicationException, Exception {
		String path= EhsConstants.IFileConstants.UPLOAD_PATH_COSTING_QUOTATION + "/"+ workPermitModel.getId() + "/";
		Optional<WorkPermitModel> workPermitUpdate = workRepository.findById(workPermitModel.getId());
		if(!attachmentFile.getOriginalFilename().isEmpty())
            {
                String fileName = attachmentFile.getOriginalFilename();
                String extension = FilenameUtils.getExtension(fileName);
                String baseName=FilenameUtils.getBaseName(fileName);
                baseName = baseName.replaceAll("[^a-zA-Z0-9]", " ");
                fileName = baseName + "." + extension;
                workPermitUpdate.get().setEhsAttachment(path+fileName);
                InputStream is = attachmentFile.getInputStream();
                File file = new File(path);
                file.setReadable(true, false);
                file.setExecutable(true, false);
                file.setWritable(true, false);
                if(!file.exists()) {
                file.mkdirs();
                }
                file.setReadable(true, false);
                file.setExecutable(true, false);
                file.setWritable(true, false);
                Files.copy(is, Paths.get(path + fileName), StandardCopyOption.REPLACE_EXISTING);
                is.close();
            }
		
		
	}
	@Override
	public void updateWorkPermitData(long workPermitId,WorkPermitModel workPermitmodel) throws ApplicationException, Exception {
		Optional<WorkPermitModel>workPermitUpdate=workRepository.findById(workPermitId);
		workPermitUpdate.get().setWorkPermitStatus(1);
		workPermitUpdate.get().setUserComment(workPermitmodel.getUserComment());
		workRepository.save(workPermitUpdate.get());
		Optional<WorkPermitAction>workPermitActionUpdate=workActionRepository.findByEhsIdAndEhsAction(workPermitId,0);
		workPermitActionUpdate.get().setEhsAction(1);
		workPermitActionUpdate.get().setEhsActionDate(workPermitmodel.getRegDate());
		workPermitActionUpdate.get().setEhsActionTime(workPermitmodel.getRegTime());
		workPermitActionUpdate.get().setEhsComment(workPermitmodel.getUserComment());
		workActionRepository.save(workPermitActionUpdate.get());
	}
	
	@Override
	public void workPermitMailSend() throws ApplicationException, Exception {
		List<WorkPermitModel>workPermitModelSend=workRepository.findByWorkPermitStatusOrderByIdDesc(4);
			for(int i=0;i<workPermitModelSend.size();i++) {
				String dateString1 = workPermitModelSend.get(i).getComplectionDate();
				if(!dateString1.equalsIgnoreCase("")) {
					String dateString =dateString1.trim();
					 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
					 LocalDate specificDate = LocalDate.parse(dateString, formatter);
					LocalDate today = LocalDate.now();
					long daysBetween = ChronoUnit.DAYS.between(specificDate, today);
					Optional<User> userMail = userRepository.findByEmployeeCode(workPermitModelSend.get(i).getRegBy());
					String sendUserMail=userMail.get().getEmployeeEmail();
					String userName = userMail.get().getEmployeeFname()+" "+userMail.get().getEmployeeLname();
					if(daysBetween >= 2) {
						String toUser = sendUserMail;
						String ccUser = null;
						String[] emailIdsUser = {};
						String msgBodyUser = "<div><p>Dear Sir / Ma'am,</p> "
								+ "<p>The Work Permit request Pending for closer at your login.</p>"
								+ "<p>Work permit details are as below :</p>"
								+ "<ol>"
								+ "<li><b>Nature of work </b>: "+workPermitModelSend.get(i).getNatureOfWork()+"</li>"
								+ "<li><b>Start date & Time </b>: "+workPermitModelSend.get(i).getStartDate()+"	"+workPermitModelSend.get(i).getStartTime()+"</li>"
								+ "<li><b>Expected Date Of Completion</b>: "+workPermitModelSend.get(i).getComplectionDate()+"</li>"
								+ "</ol>"
								+ "<p>Kindly visit ( <a href='https://www.rucha.co.in/portal'>https://www.rucha.co.in/portal</a> ).</p>";
				  		String msgSubjectUser = "Pending Work Permit Request For Closer "+userName;
				  		mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
					}
				}
			}
		
	}
	@Override
	public void updateWorkPermit(WorkPermitModel workPermit, String contactNo, String contractorName,
			String contractorEmail, String comment, List<String> array1, List<String> array2, List<String> array3,
			List<String> array4, List<String> array5, List<String> array6, List<String> array7, List<String> array8)
			throws ApplicationException, Exception {
			
		AllHeadPlantMaster allHeadPlantMaster = allHeadPlantRepository.findByPlantId(workPermit.getPlantId());
		
		if(allHeadPlantMaster!=null) 
		{
			Optional<WorkPermitAction> updateWorkActionStatus = workActionRepository.findByEhsIdAndEhsAction(workPermit.getId(),2);
			updateWorkActionStatus.get().setEhsAction(22);
			workActionRepository.save(updateWorkActionStatus.get());
			
			Optional<WorkPermitAction> updateWorkActionStatus2 = workActionRepository.findByEhsIdAndEhsAction(workPermit.getId(),0);
			updateWorkActionStatus2.get().setEhsAction(33);
			updateWorkActionStatus2.get().setEhsActionDate(workPermit.getRegDate());
			updateWorkActionStatus2.get().setEhsActionTime(workPermit.getRegTime());
			updateWorkActionStatus2.get().setEhsComment(comment);
			workActionRepository.save(updateWorkActionStatus2.get());
			
			Optional<WorkPermitModel> updateWorkPermitMaster = workRepository.findById(workPermit.getId());
			updateWorkPermitMaster.get().setComplectionDate(workPermit.getComplectionDate());
			updateWorkPermitMaster.get().setNatureOfWork(workPermit.getNatureOfWork());
			updateWorkPermitMaster.get().setPartyType(workPermit.getPartyType());
			updateWorkPermitMaster.get().setPlantId(workPermit.getPlantId());
			updateWorkPermitMaster.get().setProactiveEque(workPermit.getProactiveEque());
			updateWorkPermitMaster.get().setSafetyPrecaution(workPermit.getSafetyPrecaution());
			updateWorkPermitMaster.get().setStartDate(workPermit.getStartDate());
			updateWorkPermitMaster.get().setStartTime(workPermit.getStartTime());
			updateWorkPermitMaster.get().setWorkPermitStatus(0);
			workRepository.save(updateWorkPermitMaster.get());
			
			Optional<ContractorModel> updateContractorMaster = contractorDetailsRepository.findByWorkPermitId(workPermit.getId());
			updateContractorMaster.get().setContactNo(contactNo);
			updateContractorMaster.get().setContractorEmail(contractorEmail);
			updateContractorMaster.get().setContractorName(contractorName);
			contractorDetailsRepository.save(updateContractorMaster.get());
		
			WorkPermitAction action = new WorkPermitAction();
			action.setEhsId(workPermit.getId());
			action.setEmpCode(workPermit.getRegBy());
			action.setEhsLevelOf(1);			
			action.setEhsActionAuthoId(allHeadPlantMaster.getPlantHeadId());
			action.setEhsAction(0);
			action.setEhsActionDate(workPermit.getRegDate());
			action.setEhsActionTime(workPermit.getRegTime());
			workActionRepository.save(action);	
			
			
			List<WorkMenModel> worMenAttdenceList = workMenRepository.findByWorkPermitIDOrderByIdAsc(workPermit.getId());
			int i=0;
			
			for(i=0;i<worMenAttdenceList.size();i++) {
				Optional<WorkMenModel> updateWorkMen = workMenRepository.findById(worMenAttdenceList.get(i).getId());
				if(array1.get(0)!="" && i==1)
				{
					updateWorkMen.get().setWorkmenName(array1.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array1.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				if(array2.get(0)!="" && i==2)
				{
					updateWorkMen.get().setWorkmenName(array2.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array2.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				if(array3.get(0)!="" && i==3)
				{
					updateWorkMen.get().setWorkmenName(array3.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array3.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				if(array4.get(0)!="" && i==4)
				{
					updateWorkMen.get().setWorkmenName(array4.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array4.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				if(array5.get(0)!="" && i==5)
				{
					updateWorkMen.get().setWorkmenName(array5.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array5.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				if(array6.get(0)!="" && i==6)
				{
					updateWorkMen.get().setWorkmenName(array6.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array6.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				if(array7.get(0)!="" && i==7)
				{
					updateWorkMen.get().setWorkmenName(array7.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array7.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				if(array8.get(0)!="" && i==8)
				{
					updateWorkMen.get().setWorkmenName(array8.get(0));
					updateWorkMen.get().setWorkmenInsuranceNo(array8.get(1));
					workMenRepository.save(updateWorkMen.get());
				}
				
			}
			for(i=i+1;i<9;i++) {
				if(array1.get(0)!="" && i==1)
				{
					WorkMenModel workMenModel1 = new WorkMenModel();
					workMenModel1.setWorkmenName(array1.get(0));
					workMenModel1.setWorkmenInsuranceNo(array1.get(1));
					workMenModel1.setWorkPermitID(workPermit.getId());
					workMenModel1.setRegDate(workPermit.getRegDate());
					workMenModel1.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel1);
				}
				if(array2.get(0)!="" && i==2)
				{
					WorkMenModel workMenModel2 = new WorkMenModel();
					workMenModel2.setWorkmenName(array2.get(0));
					workMenModel2.setWorkmenInsuranceNo(array2.get(1));
					workMenModel2.setWorkPermitID(workPermit.getId());
					workMenModel2.setRegDate(workPermit.getRegDate());
					workMenModel2.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel2);
				}
				
				if(array3.get(0)!="" && i==3)
				{
					WorkMenModel workMenModel3 = new WorkMenModel();
					workMenModel3.setWorkmenName(array3.get(0));
					workMenModel3.setWorkmenInsuranceNo(array3.get(1));
					workMenModel3.setWorkPermitID(workPermit.getId());
					workMenModel3.setRegDate(workPermit.getRegDate());
					workMenModel3.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel3);
				}
				
				if(array4.get(0)!="" && i==4)
				{
					WorkMenModel workMenModel4 = new WorkMenModel();
					workMenModel4.setWorkmenName(array4.get(0));
					workMenModel4.setWorkmenInsuranceNo(array4.get(1));
					workMenModel4.setWorkPermitID(workPermit.getId());
					workMenModel4.setRegDate(workPermit.getRegDate());
					workMenModel4.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel4);
				}
				
				if(array5.get(0)!="" && i==5)
				{
					WorkMenModel workMenModel5 = new WorkMenModel();
					workMenModel5.setWorkmenName(array5.get(0));
					workMenModel5.setWorkmenInsuranceNo(array5.get(1));
					workMenModel5.setWorkPermitID(workPermit.getId());
					workMenModel5.setRegDate(workPermit.getRegDate());
					workMenModel5.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel5);
				}
				
				if(array6.get(0)!="" && i==6)
				{
					WorkMenModel workMenModel6 = new WorkMenModel();
					workMenModel6.setWorkmenName(array6.get(0));
					workMenModel6.setWorkmenInsuranceNo(array6.get(1));
					workMenModel6.setWorkPermitID(workPermit.getId());
					workMenModel6.setRegDate(workPermit.getRegDate());
					workMenModel6.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel6);
				}
				
				if(array7.get(0)!="" && i==7)
				{
					WorkMenModel workMenModel7 = new WorkMenModel();
					workMenModel7.setWorkmenName(array7.get(0));
					workMenModel7.setWorkmenInsuranceNo(array7.get(1));
					workMenModel7.setWorkPermitID(workPermit.getId());
					workMenModel7.setRegDate(workPermit.getRegDate());
					workMenModel7.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel7);
				}
				
				if(array8.get(0)!="" && i==8)
				{
					WorkMenModel workMenModel8 = new WorkMenModel();
					workMenModel8.setWorkmenName(array8.get(0));
					workMenModel8.setWorkmenInsuranceNo(array8.get(1));
					workMenModel8.setWorkPermitID(workPermit.getId());
					workMenModel8.setRegDate(workPermit.getRegDate());
					workMenModel8.setRegTime(workPermit.getRegTime());
					workMenRepository.save(workMenModel8);
				}
			}
		
			
			/**
			 * Fetch Employee details
			 */
			Optional<User> fetchEmpDetails = userRepository.findByEmployeeCode(workPermit.getRegBy());
			String EmpName=fetchEmpDetails.get().getEmployeeFname()+" "+fetchEmpDetails.get().getEmployeeLname();
			
			/**
			 * Fetch Contractor  Details
			 */
			Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findByWorkPermitId(workPermit.getId());
			String contractornm=fetchContractorDetails.get().getContractorName();
			
			/**
			 * Fetch Plant Hr Details
			 */
			Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getPlantHeadId());
			String plantHrEmail=fetchPlantHeadEmail.get().getEmployeeEmail();
			
			//Mail to user 
			
			String toUser = plantHrEmail;
			String ccUser = null;
			String[] emailIdsUser = {};
			String msgBodyUser = "<div><p>Dear Sir / Ma'am,</p> "
							+ "<p>The work permit request re-submitted by "+EmpName+" and pending at your login please take neccessary action.</p>"
							+ "<p>Work permit details are as below :</p>"
							+ "<ol>"
							+ "<li><b>Nature of work </b>: "+workPermit.getNatureOfWork()+"</li>"
							+ "<li><b>Start date & Time </b>: "+workPermit.getStartDate()+"	"+workPermit.getStartTime()+"</li>"
							+ "<li><b>Expected Date Of Completion</b>: "+workPermit.getComplectionDate()+"</li>"
							+ "<li><b>Contractor Name</b>: "+contractornm+"</li>"
							+ "</ol>"
							+ "<p>Kindly visit ( <a href='https://www.rucha.co.in/portal'>https://www.rucha.co.in/portal</a> ).</p>"
							+ "<p><b>Yours Sincerely</b><br>"+EmpName+"</p></div>";
	  		String msgSubjectUser = "New Work Permit Request Re-submitted By "+EmpName;
	  		mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
	  		
		}
		else {
			throw new ApplicationException(IResponseCode.PLANT_HEAD_NOT_SET, IResponseMessage.PLANT_HEAD_NOT_SET);	
		}
		
	}
	@Override
	public List<WorkPermitModel> securityWorkPermitReqList(int status, String plant_code)
			throws ApplicationException, Exception {
		Optional<Plant> getPlantName=plantRepository.findByPlantCode(plant_code);
		return workRepository.findByWorkPermitStatusAndPlantIdAndStartDateWithinLast60Days(status,(int)getPlantName.get().getPlantId());
	}
	
}
