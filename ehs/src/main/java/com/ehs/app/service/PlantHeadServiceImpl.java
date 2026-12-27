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
import com.ehs.app.dao.EhsDao;
import com.ehs.app.dto.WorkPermitActionDTO;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.User;
import com.ehs.app.login.repository.UserRepository;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.AllHeadPlantMaster;
import com.ehs.app.model.ContractorModel;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.repository.AllHeadPlantRepository;
import com.ehs.app.repository.ContractorDetailsRepository;
import com.ehs.app.repository.WorkActionRepository;
import com.ehs.app.repository.WorkPermitRepository;
@EnableAsync
@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class PlantHeadServiceImpl extends BaseService implements IPlantHeadService {

	@Autowired
	EhsDao ehsDao;
	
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

	@Autowired
	PlantApproverService plantApproverService;
	
	@Override
	public List<WorkPermitActionDTO> getPlantHeadPendingList(int ehs_action,long ehs_action_autho, long ehs_autho_level) throws ApplicationException, Exception {
		
		return ehsDao.getApprovals(ehs_action, ehs_action_autho,(int) ehs_autho_level);

	}

	@Override
	public Object fetchworkPermitHistory(long work_id) throws ApplicationException, Exception {
		return ehsDao.getHistory(work_id);
	}

	@Override
	public void updatePlantHeadAction(WorkPermitAction workPermitAction) throws ApplicationException, Exception {

		// Approver-1 (Plant Head). Dynamic flow (PlantApproverService): on approve, the next level is
		// looked up NOW in Login Access, so an Approver-2 added while the request was in progress is used.
		PlantApproverService.Route route = null;
		if (workPermitAction.getEhsAction() == 1) {
			WorkPermitModel permit = workPermitRepository.findById(workPermitAction.getEhsId()).get();
			route = plantApproverService.route(permit.getPlantId(), permit.getRegBy(), PlantApproverService.LEVEL_1);
			if (!route.hasNext()) {
				// No Approver-2 for this plant: Approver-1 gives the final approval. "Approver-2 Skipped"
				// row first, then the existing final-approval code (closure step, status 4), unchanged.
				plantApproverService.writeRoute(permit.getId(), permit.getRegBy(), route,
						workPermitAction.getEhsActionDate(), workPermitAction.getEhsActionTime());
				updateSeftyOfficerAction(workPermitAction);
				return;
			}
		}

		Optional<WorkPermitAction> updateWorkActionStatus = workActionRepository.findByEhsIdAndEhsAction(workPermitAction.getEhsId(),0);
		System.out.println("Date from frontend===="+workPermitAction.getEhsActionDate());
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
		Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findTopByWorkPermitIdOrderByContractorIdDesc(updateWorkPermitStatus.get().getId());
		String contractornm=fetchContractorDetails.get().getContractorName();
		
			/**
			 * Fetch Employee details
			 */
			Optional<User> fetchEmpDetails = userRepository.findByEmployeeCode(updateWorkPermitStatus.get().getRegBy());
			String EmpName=fetchEmpDetails.get().getEmployeeFname()+" "+fetchEmpDetails.get().getEmployeeLname();
			String EmpEmail=fetchEmpDetails.get().getEmployeeEmail();
			
			
			
			
			if(workPermitAction.getEhsAction()==1) {
				
				// Approver-2 (Safety Officer) of this plant, found above: the request is now pending with them.
				Integer safetyOfficerId = route.approver;
				plantApproverService.writeRoute(workPermitAction.getEhsId(), updateWorkPermitStatus.get().getRegBy(), route, null, null);
				
				// The plant head is whoever this request was pending at.
				Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(updateWorkActionStatus.get().getEhsActionAuthoId());
				Optional<User> fetchPlantSeftyEmail = userRepository.findByEmployeeCode(safetyOfficerId);

				//Mail to user
		  		ArrayList<String> emailList = new ArrayList<>();
				emailList.add(EmpEmail);
				fetchPlantSeftyEmail.ifPresent(u -> emailList.add(u.getEmployeeEmail()));
				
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
				// The plant head is whoever this request was pending at.
				Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(updateWorkActionStatus.get().getEhsActionAuthoId());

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
			Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findTopByWorkPermitIdOrderByContractorIdDesc(updateWorkPermitStatus.get().getId());
			String contractornm=fetchContractorDetails.get().getContractorName();
			String contractorEmail=fetchContractorDetails.get().getContractorEmail();
			
			/**
			 * Fetch Plant Hr Details
			 */
			
			// Plant head from new_ehs_login_access (falls back to the safety officer who acted, for
			// the mail signature). Plant HR still comes from allhead_plant_master: mail copy only.
			Integer plantHeadId = plantApproverService.findPlantHead(updateWorkPermitStatus.get().getPlantId());
			AllHeadPlantMaster allHeadPlantMaster = allHeadPlantRepository.findByPlantId(updateWorkPermitStatus.get().getPlantId());

			Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(
					plantHeadId != null ? plantHeadId : updateWorkActionStatus.get().getEhsActionAuthoId());
			Optional<User> fetchPlantHrEmail = allHeadPlantMaster != null
					? userRepository.findByEmployeeCode(allHeadPlantMaster.getPlantHrId())
					: Optional.empty();
			String plantHrName=fetchPlantHeadEmail.map(u -> u.getEmployeeFname()+"  "+u.getEmployeeLname()).orElse("");
			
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
				fetchPlantHrEmail.ifPresent(u -> emailList.add(u.getEmployeeEmail()));
				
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
