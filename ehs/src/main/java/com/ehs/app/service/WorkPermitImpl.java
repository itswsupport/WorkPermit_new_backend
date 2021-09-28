package com.ehs.app.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ehs.app.baseservice.BaseService;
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
//				workMenModel1.setDay1(Integer.parseInt(array1.get(2)));
//				workMenModel1.setDay2(Integer.parseInt(array1.get(3)));
//				workMenModel1.setDay3(Integer.parseInt(array1.get(4)));
//				workMenModel1.setDay4(Integer.parseInt(array1.get(5)));
//				workMenModel1.setDay5(Integer.parseInt(array1.get(6)));
//				workMenModel1.setDay6(Integer.parseInt(array1.get(7)));
//				workMenModel1.setDay7(Integer.parseInt(array1.get(8)));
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
//				workMenModel2.setDay1(Integer.parseInt(array2.get(2)));
//				workMenModel2.setDay2(Integer.parseInt(array2.get(3)));
//				workMenModel2.setDay3(Integer.parseInt(array2.get(4)));
//				workMenModel2.setDay4(Integer.parseInt(array2.get(5)));
//				workMenModel2.setDay5(Integer.parseInt(array2.get(6)));
//				workMenModel2.setDay6(Integer.parseInt(array2.get(7)));
//				workMenModel2.setDay7(Integer.parseInt(array2.get(8)));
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
//				workMenModel3.setDay1(Integer.parseInt(array3.get(2)));
//				workMenModel3.setDay2(Integer.parseInt(array3.get(3)));
//				workMenModel3.setDay3(Integer.parseInt(array3.get(4)));
//				workMenModel3.setDay4(Integer.parseInt(array3.get(5)));
//				workMenModel3.setDay5(Integer.parseInt(array3.get(6)));
//				workMenModel3.setDay6(Integer.parseInt(array3.get(7)));
//				workMenModel3.setDay7(Integer.parseInt(array3.get(8)));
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
//				workMenModel4.setDay1(Integer.parseInt(array4.get(2)));
//				workMenModel4.setDay2(Integer.parseInt(array4.get(3)));
//				workMenModel4.setDay3(Integer.parseInt(array4.get(4)));
//				workMenModel4.setDay4(Integer.parseInt(array4.get(5)));
//				workMenModel4.setDay5(Integer.parseInt(array4.get(6)));
//				workMenModel4.setDay6(Integer.parseInt(array4.get(7)));
//				workMenModel4.setDay7(Integer.parseInt(array4.get(8)));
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
//				workMenModel5.setDay1(Integer.parseInt(array5.get(2)));
//				workMenModel5.setDay2(Integer.parseInt(array5.get(3)));
//				workMenModel5.setDay3(Integer.parseInt(array5.get(4)));
//				workMenModel5.setDay4(Integer.parseInt(array5.get(5)));
//				workMenModel5.setDay5(Integer.parseInt(array5.get(6)));
//				workMenModel5.setDay6(Integer.parseInt(array5.get(7)));
//				workMenModel5.setDay7(Integer.parseInt(array5.get(8)));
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
//				workMenModel6.setDay1(Integer.parseInt(array6.get(2)));
//				workMenModel6.setDay2(Integer.parseInt(array6.get(3)));
//				workMenModel6.setDay3(Integer.parseInt(array6.get(4)));
//				workMenModel6.setDay4(Integer.parseInt(array6.get(5)));
//				workMenModel6.setDay5(Integer.parseInt(array6.get(6)));
//				workMenModel6.setDay6(Integer.parseInt(array6.get(7)));
//				workMenModel6.setDay7(Integer.parseInt(array6.get(8)));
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
//				workMenModel7.setDay1(Integer.parseInt(array7.get(2)));
//				workMenModel7.setDay2(Integer.parseInt(array7.get(3)));
//				workMenModel7.setDay3(Integer.parseInt(array7.get(4)));
//				workMenModel7.setDay4(Integer.parseInt(array7.get(5)));
//				workMenModel7.setDay5(Integer.parseInt(array7.get(6)));
//				workMenModel7.setDay6(Integer.parseInt(array7.get(7)));
//				workMenModel7.setDay7(Integer.parseInt(array7.get(8)));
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
//				workMenModel8.setDay1(Integer.parseInt(array8.get(2)));
//				workMenModel8.setDay2(Integer.parseInt(array8.get(3)));
//				workMenModel8.setDay3(Integer.parseInt(array8.get(4)));
//				workMenModel8.setDay4(Integer.parseInt(array8.get(5)));
//				workMenModel8.setDay5(Integer.parseInt(array8.get(6)));
//				workMenModel8.setDay6(Integer.parseInt(array8.get(7)));
//				workMenModel8.setDay7(Integer.parseInt(array8.get(8)));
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
	  		String from = "no-reply@rucha.co.in";
	  		String to = plantHrEmail;
	  		String msgBody = "Dear Sir / Ma'am,"+".\n"
	  						+"The new work permit request generated by "+EmpName+" and pending at your login please take neccessary action.\n"
	  						+"Work permit details are as below : \n\n"
	  						+ "Nature of work : "+workPermit.getNatureOfWork()+"\n"
	  						+ "Start date & Time : "+workPermit.getStartDate()+"	"+workPermit.getStartTime()+"\n"
	  						+ "Expected Date Of Completion : "+workPermit.getComplectionDate()+"\n"
	  						+ "Contractor Name : "+contractornm+"\n\n"
	  						+ "Kindly visit ( https://www.rucha.co.in/portal ).\n\n"
	  		                +"Yours Sincerely,\n "+EmpName;
	  		String msgSubject = "New Work Permit Request Generated By "+EmpName;
			try {    			
				SimpleMailMessage message = new SimpleMailMessage(); 
				message.setFrom(from);
				message.setTo(to,"itswsupport@ruchagroup.com");
				message.setSubject(msgSubject);
				message.setText(msgBody);
			    emailSender.send(message);    			
			}     		
			catch (Exception e) {
				throw new RuntimeException(e);
			}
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
	

}
