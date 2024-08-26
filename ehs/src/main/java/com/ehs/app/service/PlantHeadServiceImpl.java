package com.ehs.app.service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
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
	
	@Override
	public Object getPlantHeadPendingList(int ehs_action,long ehs_action_autho) throws ApplicationException, Exception {
		
		List<WorkPermitAction> PendingList= (List<WorkPermitAction>) plantHeadActionRepository.findByEhsActionAndEhsActionAuthoId(ehs_action,ehs_action_autho);
		return PendingList;
	}

	@Override
	public Object fetchworkPermitHistory(long work_id) throws ApplicationException, Exception {
		List<WorkPermitAction> workPermitHistory= (List<WorkPermitAction>) plantHeadActionRepository.findByEhsId(work_id);
		return workPermitHistory;
	}

	@Override
	public void updatePlantHeadAction(WorkPermitAction workPermitAction) throws ApplicationException, Exception {
		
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
			String plantHrEmail=fetchPlantHeadEmail.get().getEmployeeEmail();
			String plantHrName=fetchPlantHeadEmail.get().getEmployeeFname()+"  "+fetchPlantHeadEmail.get().getEmployeeLname();
			
			if(workPermitAction.getEhsAction()==1) {
				//Mail to user 
		  		String from = "no-reply@rucha.co.in";
		  		String to = contractorEmail;
		  		String msgBody = "Dear Mr. "+contractornm+".\n"
		  						+"Please find your Permit to work application approved to initiate your work.\r\n"
		  						+ "Please submit a signed copy of this document to the concerned HR person,"
		  						+ " with necessary documents.\n\n"
		  						+ "Click here to print the copy of work permit (https://replportal.co.in:8443/ui-ehs/print_view.jsp?id="+encodedId+" ).\n\n"
		  		                +"Yours Sincerely,\n "+plantHrName;
		  		String msgSubject = "Your Permit to work application approved to initiate your work";
				try {    			
					SimpleMailMessage message = new SimpleMailMessage(); 
					message.setFrom(from);
					message.setTo(to);
					message.setSubject(msgSubject);
					message.setText(msgBody);
//				    emailSender.send(message);    			
				}     		
				catch (Exception e) {
					throw new RuntimeException(e);
			}
		
		
				//Mail to user 
		  		String fromUser = "no-reply@rucha.co.in";
		  		String toUser = EmpEmail;
		  		String msgBodyUser = "Dear "+EmpName+" \n"
		  						+"Your PTW application is approved by Plant Head. \n"
		  						+"Work permit details are as below : \n"
		  						+ "Nature of work : "+updateWorkPermitStatus.get().getNatureOfWork()+"\n"
		  						+ "Start date & Time : "+updateWorkPermitStatus.get().getStartDate()+"	"+updateWorkPermitStatus.get().getStartTime()+"\n"
		  						+ "Expected Date Of Completion : "+updateWorkPermitStatus.get().getComplectionDate()+"\n"
		  						+ "Contractor Name : "+contractornm+"\n\n"
		  						+ "Kindly visit ( https://www.rucha.co.in/portal ).\n\n"
		  		                +"Yours Sincerely,\n "+plantHrName;
		  		String msgSubjectUser = "Your PTW application is approved by Plant Head";
				try {    			
					SimpleMailMessage message = new SimpleMailMessage(); 
					message.setFrom(fromUser);
					message.setTo(toUser);
					message.setSubject(msgSubjectUser);
					message.setText(msgBodyUser);
//				    emailSender.send(message);    			
				}     		
				catch (Exception e) {
					throw new RuntimeException(e);
				}
			}
			else
			{
				
				//Mail to user 
		  		String fromUser = "no-reply@rucha.co.in";
		  		String toUser = EmpEmail;
		  		String msgBodyUser = "Dear "+EmpName+" \n"
		  						+"Your PTW application is rejected by Plant Head. \n"
		  						+"Work permit details are as below : \n"
		  						+ "Nature of work : "+updateWorkPermitStatus.get().getNatureOfWork()+"\n"
		  						+ "Start date & Time : "+updateWorkPermitStatus.get().getStartDate()+"	"+updateWorkPermitStatus.get().getStartTime()+"\n"
		  						+ "Expected Date Of Completion : "+updateWorkPermitStatus.get().getComplectionDate()+"\n"
		  						+ "Contractor Name : "+contractornm+"\n\n"
		  						+ "Kindly visit ( https://www.rucha.co.in/portal ).\n\n"
		  		                +"Yours Sincerely,\n "+plantHrName;
		  		String msgSubjectUser = "Your PTW application is rejected by Plant Head";
				try {    			
					SimpleMailMessage message = new SimpleMailMessage(); 
					message.setFrom(fromUser);
					message.setTo(toUser);
					message.setSubject(msgSubjectUser);
					message.setText(msgBodyUser);
//				    emailSender.send(message);    			
				}     		
				catch (Exception e) {
					throw new RuntimeException(e);
				}
			}
		
	}

}
