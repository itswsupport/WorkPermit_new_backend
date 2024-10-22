package com.ehs.app.service;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ehs.app.baseservice.BaseService;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.User;
import com.ehs.app.login.repository.UserRepository;
import com.ehs.app.model.AllHeadPlantMaster;
import com.ehs.app.model.ContractorModel;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.repository.AllHeadPlantRepository;
import com.ehs.app.repository.ContractorDetailsRepository;
import com.ehs.app.repository.PlantHeadActionRepository;
import com.ehs.app.repository.WorkActionRepository;
import com.ehs.app.repository.WorkPermitRepository;
@EnableAsync
@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class PlantHeadServiceImpl extends BaseService implements IPlantHeadService {

	@Autowired
	PlantHeadActionRepository plantHeadActionRepository;
	
	@Autowired
	WorkPermitRepository workPermitRepository;
	
	@Autowired
	WorkActionRepository workActionRepository;
	
	@Autowired
    private JavaMailSender emailSender;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	ContractorDetailsRepository contractorDetailsRepository;
	
	@Autowired
	AllHeadPlantRepository allHeadPlantRepository;
	
	@Autowired
	MailService mailService;
	
	@Override
	public List<WorkPermitAction> getPlantHeadPendingList(int ehs_action,long ehs_action_autho, long ehs_autho_level) throws ApplicationException, Exception {
		
		return plantHeadActionRepository.findByEhsActionAndEhsActionAuthoIdAndEhsLevelOfOrderByIdDesc(ehs_action, ehs_action_autho,(int) ehs_autho_level);

	}

	@Override
	public Object fetchworkPermitHistory(long work_id) throws ApplicationException, Exception {
		List<WorkPermitAction> workPermitHistory= (List<WorkPermitAction>) plantHeadActionRepository.findByEhsIdOrderByIdAsc(work_id);
		return workPermitHistory;
	}

	@Override
	public void updatePlantHeadAction(WorkPermitAction workPermitAction) throws ApplicationException, Exception {
		
		Optional<WorkPermitAction> updateWorkActionStatus = workActionRepository.findByEhsIdAndEhsAction(workPermitAction.getEhsId(),0);
		updateWorkActionStatus.get().setEhsActionDate(workPermitAction.getEhsActionDate());
		updateWorkActionStatus.get().setEhsActionTime(workPermitAction.getEhsActionTime());
		updateWorkActionStatus.get().setEhsAction(workPermitAction.getEhsAction());
		updateWorkActionStatus.get().setEhsComment(workPermitAction.getEhsComment());
		workActionRepository.save(updateWorkActionStatus.get());
			
			
		Optional<WorkPermitModel> updateWorkPermitStatus = workPermitRepository.findById(workPermitAction.getEhsId());
		if(workPermitAction.getEhsAction()==2) {
			updateWorkPermitStatus.get().setWorkPermitStatus(2);
		}else {
			updateWorkPermitStatus.get().setWorkPermitStatus(0);
		}
		workPermitRepository.save(updateWorkPermitStatus.get());
		
		/**
		 * Fetch Contractor  Details
		 */
		Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findByWorkPermitId(updateWorkPermitStatus.get().getId());
		String contractornm=fetchContractorDetails.get().getContractorName();
		
			/**
			 * Fetch Employee details
			 */
			Optional<User> fetchEmpDetails = userRepository.findByEmployeeCode(updateWorkPermitStatus.get().getRegBy());
			String EmpName=fetchEmpDetails.get().getEmployeeFname()+" "+fetchEmpDetails.get().getEmployeeLname();
			String EmpEmail=fetchEmpDetails.get().getEmployeeEmail();
			
			
			
			
			if(workPermitAction.getEhsAction()==1) {
				
				AllHeadPlantMaster allHeadPlantMaster = allHeadPlantRepository.findByPlantId(updateWorkPermitStatus.get().getPlantId());
				WorkPermitAction action = new WorkPermitAction();
				action.setEhsId(workPermitAction.getEhsId());
				action.setEmpCode(updateWorkActionStatus.get().getEmpCode());
				action.setEhsActionAuthoId(allHeadPlantMaster.getSafetyOfficerCoo());
				action.setEhsAction(0);
				action.setEhsLevelOf(2);
				action.setEhsActionDate(null);
				action.setEhsActionTime(null);
				workActionRepository.save(action);
				
				Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getPlantHeadId());
				Optional<User> fetchPlantSeftyEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getSafetyOfficerCoo());
		
				//Mail to user 
		  		ArrayList<String> emailList = new ArrayList<>();
				emailList.add(EmpEmail);
				emailList.add(fetchPlantSeftyEmail.get().getEmployeeEmail());
				
		  		String toUser = null;
				String ccUser = null;
				String[] emailIdsUser = emailList.toArray(new String[0]);
				String msgBodyUser = "<div><p>Dear Sir,</p> "
								+ "<p>PTW application is approved by Plant Head.</p>"
								+ "<p>Work permit details are as below :</p>"
								+ "<ol>"
								+ "<li><b>Nature of work </b>: "+updateWorkPermitStatus.get().getNatureOfWork()+"</li>"
								+ "<li><b>Start date & Time </b>: "+updateWorkPermitStatus.get().getStartDate()+"	"+updateWorkPermitStatus.get().getStartTime()+"</li>"
								+ "<li><b>Expected Date Of Completion</b>: "+updateWorkPermitStatus.get().getComplectionDate()+"</li>"
								+ "<li><b>Contractor Name</b>: "+contractornm+"</li>"
								+ "</ol>"
								+ "<p>Kindly visit ( <a href='https://replportal.co.in:8443/portal/'>https://replportal.co.in:8443/portal/</a> ).</p>"
								+ "<p><b>Yours Sincerely</b><br>"+fetchPlantHeadEmail.get().getEmployeeFname()+"  "+fetchPlantHeadEmail.get().getEmployeeLname()+"</p></div>";
		  		String msgSubjectUser = "PTW application is approved by Plant Head.";
		  		mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
			}
			else
			{
				AllHeadPlantMaster allHeadPlantMaster = allHeadPlantRepository.findByPlantId(updateWorkPermitStatus.get().getPlantId());
				Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getPlantHeadId());
				
				WorkPermitAction action = new WorkPermitAction();
				action.setEhsId(workPermitAction.getEhsId());
				action.setEmpCode(updateWorkActionStatus.get().getEmpCode());
				action.setEhsActionAuthoId(updateWorkActionStatus.get().getEmpCode());
				action.setEhsAction(0);
				action.setEhsLevelOf(0);
				action.setEhsActionDate(null);
				action.setEhsActionTime(null);
				workActionRepository.save(action);
				
				
				//Mail to user 
				String toUser = EmpEmail;
				String ccUser = null;
				String[] emailIdsUser = {};
				String msgBodyUser = "<div><p>Dear "+EmpName+",</p> "
								+ "<p>Your PTW application is rejected by Plant Head.</p>"
								+ "<p>Work permit details are as below :</p>"
								+ "<ol>"
								+ "<li><b>Nature of work </b>: "+updateWorkPermitStatus.get().getNatureOfWork()+"</li>"
								+ "<li><b>Start date & Time </b>: "+updateWorkPermitStatus.get().getStartDate()+"	"+updateWorkPermitStatus.get().getStartTime()+"</li>"
								+ "<li><b>Expected Date Of Completion</b>: "+updateWorkPermitStatus.get().getComplectionDate()+"</li>"
								+ "<li><b>Contractor Name</b>: "+contractornm+"</li>"
								+ "</ol>"
								+ "<p>Kindly visit ( <a href='https://replportal.co.in:8443/portal/'>https://replportal.co.in:8443/portal/</a> ).</p>"
								+ "<p><b>Yours Sincerely</b><br>"+fetchPlantHeadEmail.get().getEmployeeFname()+"  "+fetchPlantHeadEmail.get().getEmployeeLname()+"</p></div>";
		  		String msgSubjectUser = "Your PTW application is rejected by Plant Head.";
		  		mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
		  		
			}
		
	}

	@Override
	public void updateSeftyOfficerAction(WorkPermitAction workPermitAction) throws ApplicationException, Exception {
		String decodedId = Integer.toString((int) workPermitAction.getEhsId());
		String encodedId = Base64.getEncoder().encodeToString(decodedId.getBytes());
			Optional<WorkPermitAction> updateWorkActionStatus = workActionRepository.findByEhsIdAndEhsAction(workPermitAction.getEhsId(),0);
			updateWorkActionStatus.get().setEhsActionDate(workPermitAction.getEhsActionDate());
			updateWorkActionStatus.get().setEhsActionTime(workPermitAction.getEhsActionTime());
			updateWorkActionStatus.get().setEhsAction(workPermitAction.getEhsAction());
			updateWorkActionStatus.get().setEhsComment(workPermitAction.getEhsComment());
			workActionRepository.save(updateWorkActionStatus.get());
			//user entry  for closer in action grid
			WorkPermitAction action = new WorkPermitAction();
			action.setEhsId(workPermitAction.getEhsId());
			action.setEmpCode(updateWorkActionStatus.get().getEmpCode());
			action.setEhsActionAuthoId(updateWorkActionStatus.get().getEmpCode());
			action.setEhsAction(0);
			action.setEhsActionDate(workPermitAction.getEhsActionDate());
			action.setEhsActionTime(workPermitAction.getEhsActionTime());
			workActionRepository.save(action);
			
			Optional<WorkPermitModel> updateWorkPermitStatus = workPermitRepository.findById(workPermitAction.getEhsId());
			if(workPermitAction.getEhsAction()==2) {
				updateWorkPermitStatus.get().setWorkPermitStatus(2);
			}else {
				//Pending at user login for closer
			updateWorkPermitStatus.get().setWorkPermitStatus(4);
			}
			workPermitRepository.save(updateWorkPermitStatus.get());
		
			/**
			 * Fetch Employee details
			 */
			Optional<User> fetchEmpDetails = userRepository.findByEmployeeCode(updateWorkPermitStatus.get().getRegBy());
			String EmpName=fetchEmpDetails.get().getEmployeeFname()+" "+fetchEmpDetails.get().getEmployeeLname();
			String EmpEmail=fetchEmpDetails.get().getEmployeeEmail();
			
			/**
			 * Fetch Contractor  Details
			 */
			Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findByWorkPermitId(updateWorkPermitStatus.get().getId());
			String contractornm=fetchContractorDetails.get().getContractorName();
			String contractorEmail=fetchContractorDetails.get().getContractorEmail();
			
			/**
			 * Fetch Plant Hr Details
			 */
			
			AllHeadPlantMaster allHeadPlantMaster = allHeadPlantRepository.findByPlantId(updateWorkPermitStatus.get().getPlantId());
			
			Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getPlantHeadId());
			Optional<User> fetchPlantHrEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getPlantHrId());
			Optional<User> fetchPlantSeftyEmail = userRepository.findByEmployeeCode(allHeadPlantMaster.getSafetyOfficerCoo());
			String plantHrEmail=fetchPlantHeadEmail.get().getEmployeeEmail();
			String plantHrName=fetchPlantHeadEmail.get().getEmployeeFname()+"  "+fetchPlantHeadEmail.get().getEmployeeLname();
			
			if(workPermitAction.getEhsAction()==1) {
				//Mail to user 
				
				String to = contractorEmail;
				String cc = null;
				String[] emailIds = {};
				
				String msgBody = "<div><p>Dear Mr. "+contractornm+",</p> "
								+ "<p>Please find your Permit to work application approved to initiate your work."
								+ "Please submit a signed copy of this document to the concerned HR person, with necessary documents.</p>"
								+ "<p>Click here to print the copy of work permit (<a href='https://replportal.co.in:8443/ui-ehs/print_view.jsp?id=" + encodedId + "'>Click Here </a> ).</p>"
								+ "<p>Yours Sincerely,<br>"+plantHrName+" ).</p>"
								+ "</div>";
		  		String msgSubject = "Your Permit to work application approved to initiate your work.";
		  		mailService.sendMail(to, cc, emailIds, msgBody, msgSubject);
		
				//Mail to user 
		  		ArrayList<String> emailList = new ArrayList<>();
				emailList.add(EmpEmail);
				emailList.add(fetchPlantHrEmail.get().getEmployeeEmail());
				
		  		String toUser = null;
				String ccUser = null;
				String[] emailIdsUser = emailList.toArray(new String[0]);
				String msgBodyUser = "<div><p>Dear Sir,</p> "
								+ "<p>PTW application is approved by Sefty Officer.</p>"
								+ "<p>Work permit details are as below :</p>"
								+ "<ol>"
								+ "<li><b>Nature of work </b>: "+updateWorkPermitStatus.get().getNatureOfWork()+"</li>"
								+ "<li><b>Start date & Time </b>: "+updateWorkPermitStatus.get().getStartDate()+"	"+updateWorkPermitStatus.get().getStartTime()+"</li>"
								+ "<li><b>Expected Date Of Completion</b>: "+updateWorkPermitStatus.get().getComplectionDate()+"</li>"
								+ "<li><b>Contractor Name</b>: "+contractornm+"</li>"
								+ "</ol>"
								+ "<p>Kindly visit ( <a href='https://replportal.co.in:8443/portal/'>https://replportal.co.in:8443/portal/</a> ).</p>"
								+ "<p><b>Yours Sincerely</b><br>"+plantHrName+"</p></div>";
		  		String msgSubjectUser = "PTW application is approved by Sefty Officer.";
		  		mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
			}
			else
			{
				
				//Mail to user 
				String toUser = EmpEmail;
				String ccUser = null;
				String[] emailIdsUser = {};
				String msgBodyUser = "<div><p>Dear "+EmpName+",</p> "
								+ "<p>Your PTW application is rejected by Sefty Officer.</p>"
								+ "<p>Work permit details are as below :</p>"
								+ "<ol>"
								+ "<li><b>Nature of work </b>: "+updateWorkPermitStatus.get().getNatureOfWork()+"</li>"
								+ "<li><b>Start date & Time </b>: "+updateWorkPermitStatus.get().getStartDate()+"	"+updateWorkPermitStatus.get().getStartTime()+"</li>"
								+ "<li><b>Expected Date Of Completion</b>: "+updateWorkPermitStatus.get().getComplectionDate()+"</li>"
								+ "<li><b>Contractor Name</b>: "+contractornm+"</li>"
								+ "</ol>"
								+ "<p>Kindly visit ( <a href='https://replportal.co.in:8443/portal/'>https://replportal.co.in:8443/portal/</a> ).</p>"
								+ "<p><b>Yours Sincerely</b><br>"+plantHrName+"</p></div>";
		  		String msgSubjectUser = "Your PTW application is rejected by Sefty Officer.";
		  		mailService.sendMail(toUser, ccUser, emailIdsUser, msgBodyUser, msgSubjectUser);
		  		
			}
		
	}
		
	}

