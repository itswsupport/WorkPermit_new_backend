package com.ehs.app.service;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ehs.app.baseservice.BaseService;
import com.ehs.app.constants.EhsConstants;
import com.ehs.app.dao.EhsDao;
import com.ehs.app.exception.ApplicationException;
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
		
			WorkPermitAction action = new WorkPermitAction();
			action.setEhsId(workPer.getId());
			action.setEmpCode(workPer.getRegBy());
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
	  		//mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
	  		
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
		pendingReqList =  workRepository.findByWorkPermitStatus(status);
		if(pendingReqList != null) {
			return pendingReqList;
		}
		return null;
	}
	@Override
	public Object getAdminApproveRequestList(int status) throws ApplicationException, Exception {
		Object approveReqList = null;
		approveReqList =  workRepository.findByWorkPermitStatus(status);
		if(approveReqList != null) {
			return approveReqList;
		}
		return null;
	}
	@Override
	public Object getAdminRejectRequestList(int status) throws ApplicationException, Exception {
		Object rejectReqList = null;
		rejectReqList =  workRepository.findByWorkPermitStatus(status);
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
		List<WorkPermitModel>workPermitModelSend=workRepository.findByWorkPermitStatus(4);
			for(int i=0;i<workPermitModelSend.size();i++) {
				String dateString1 = workPermitModelSend.get(i).getComplectionDate();
				 String dateString =dateString1.trim();
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		        LocalDate specificDate = LocalDate.parse(dateString, formatter);
				LocalDate today = LocalDate.now();
				long daysBetween = ChronoUnit.DAYS.between(specificDate, today);
				Optional<User> userMail = userRepository.findByEmployeeCode(workPermitModelSend.get(i).getRegBy());
				String sendUserMail=userMail.get().getEmployeeEmail();
				if(daysBetween>2) {
					String from = "no-reply@rucha.co.in";
			  		String to = "itswsupport@ruchagroup.com";
			  		String msgBody = "Dear Sir / Ma'am,"+".\n"
			  						+"The work permit request generated by "+sendUserMail+" and pending at your login for closer.\n"
			  						+"Work permit details are as below : \n\n"
			  						+ "Nature of work : "+workPermitModelSend.get(i).getNatureOfWork()+"\n"
			  						+ "Start date & Time : "+workPermitModelSend.get(i).getStartDate()+"	"+workPermitModelSend.get(i).getStartTime()+"\n"
			  						+ "Expected Date Of Completion : "+workPermitModelSend.get(i).getComplectionDate()+"\n"
			  						+ "Kindly visit ( https://www.rucha.co.in/portal ).\n\n";
			  		String msgSubject = "Pending Work Permit Request For Closer "+sendUserMail;
					try {    			
						SimpleMailMessage message = new SimpleMailMessage(); 
						message.setFrom(from);
						message.setTo(to);
						message.setSubject(msgSubject);
						message.setText(msgBody);
					    emailSender.send(message);    			
					}     		
					catch (Exception e) {
						throw new RuntimeException(e);
					}
//					System.out.println("<><<>work permit date1111111111111"+workPermitModelSend.get(i).getComplectionDate());
				}
//				System.out.println("<><<>work permit date"+workPermitModelSend.get(i).getComplectionDate());
			}
		
	}
//	@Override
//	public void workPermitMailSend(WorkPermitModel workPermitModel) throws ApplicationException, Exception {
//	    List<WorkPermitModel> workPermitModelSend = workRepository.findByWorkPermitStatus(4);
//	    System.out.println("workPermitModelSend size: " + workPermitModelSend.size());
//	    
//	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//	    LocalDate today = LocalDate.now();
//	    
//	    for (WorkPermitModel permit : workPermitModelSend) {
//	        String dateString = permit.getComplectionDate().trim();  // Trim any extra whitespace
//	        System.out.println("Date string: " + dateString);
//	        
//	        try {
//	            // Parse the date string
//	            LocalDate specificDate = LocalDate.parse(dateString, formatter);
//	            System.out.println("Parsed date: " + specificDate);
//	            
//	            // Calculate the number of days between today and the completion date
//	            long daysBetween = ChronoUnit.DAYS.between(specificDate, today);
//	            
//	            // If the difference is greater than 2 days, process accordingly
//	            if (daysBetween > 2) {
//	                System.out.println("Work permit date (overdue): " + permit.getComplectionDate());
//	                // Here you can implement the logic to send an email if needed
//	            }
//	        } catch (DateTimeParseException e) {
//	            System.err.println("Failed to parse date string '" + dateString + "': " + e.getMessage());
//	            // Handle the error, e.g., log it or notify the user
//	        }
//	    }
//	}

	

}
