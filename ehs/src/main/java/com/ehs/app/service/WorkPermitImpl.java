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
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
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
import com.ehs.app.dto.WorkPermitListDTO;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.Plant;
import com.ehs.app.login.model.User;
import com.ehs.app.login.repository.PlantRepository;
import com.ehs.app.login.repository.UserRepository;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.BasicDetailModel;
import com.ehs.app.model.ContractorModel;
import com.ehs.app.model.WorkMenModel;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.constants.EhsConstants.IAccessStatus;
import com.ehs.app.constants.EhsConstants.INewRoleConstants;
import com.ehs.app.model.NewLoginAccess;
import com.ehs.app.repository.NewLoginAccessRepository;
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
	PlantApproverService plantApproverService;
	@Autowired
	WorkMenRepository workMenRepository;
	
	@Autowired
	MailService mailService;
	
	@Autowired
	EhsDao ehsDao;
	
	@Autowired
	UserRepository userRepository;

	@Autowired
	NewLoginAccessRepository newLoginAccessRepository;
	
	@Autowired
    private JavaMailSender emailSender;

    private boolean hasWorkerData(List<String> workerRow) {
        return workerRow != null && !workerRow.isEmpty() && workerRow.get(0) != null && !workerRow.get(0).trim().isEmpty();
    }

    private String getWorkerName(List<String> workerRow) {
        return hasWorkerData(workerRow) ? workerRow.get(0).trim() : "";
    }

    private String getWorkerInsuranceNo(List<String> workerRow) {
        if (workerRow == null || workerRow.size() < 2 || workerRow.get(1) == null) {
            return "";
        }
        return workerRow.get(1).trim();
    }

    private void saveWorkman(List<String> workerRow, long workPermitId, WorkPermitModel workPermit) {
        if (!hasWorkerData(workerRow)) {
            return;
        }
        WorkMenModel workMenModel = new WorkMenModel();
        workMenModel.setWorkmenName(getWorkerName(workerRow));
        workMenModel.setWorkmenInsuranceNo(getWorkerInsuranceNo(workerRow));
        workMenModel.setWorkPermitID(workPermitId);
        workMenModel.setRegDate(workPermit.getRegDate());
        workMenModel.setRegTime(workPermit.getRegTime());
        workMenRepository.save(workMenModel);
    }

    private void updateWorkman(WorkMenModel workMenModel, List<String> workerRow) {
        if (!hasWorkerData(workerRow)) {
            return;
        }
        workMenModel.setWorkmenName(getWorkerName(workerRow));
        workMenModel.setWorkmenInsuranceNo(getWorkerInsuranceNo(workerRow));
        workMenRepository.save(workMenModel);
    }

	@Override
	public void insertWorkDetails(WorkPermitModel workPermit, String contactNo, String contractorName, String contractorEmail,List<String> array1,List<String> array2,List<String> array3,List<String> array4,List<String> array5,List<String> array6,List<String> array7,List<String> array8) throws ApplicationException, Exception
	{
		// Only for a plant where the requester has the USER role in Login Access.
		plantApproverService.requireUserPlant(workPermit.getPlantId(), workPermit.getRegBy());
		// Dynamic flow (PlantApproverService): the first level with an approver for this plant —
		// Approver-1, or Approver-2 when Approver-1 is not set. Neither set = refused, nothing saved.
		PlantApproverService.Route route = plantApproverService.requireRoute(workPermit.getPlantId(), workPermit.getRegBy());
		// The first approver (Approver-1, or Approver-2 when Approver-1 is skipped). The mail code
		// below is unchanged and still reads this variable by its old name.
		Integer plantHeadId = route.approver;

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

			// "Approver-X Skipped" rows, then the pending row for the first approver.
			plantApproverService.writeRoute(workPer.getId(), workPer.getRegBy(), route, workPer.getRegDate(), workPer.getRegTime());


            saveWorkman(array1, workPer.getId(), workPermit);
            saveWorkman(array2, workPer.getId(), workPermit);
            saveWorkman(array3, workPer.getId(), workPermit);
            saveWorkman(array4, workPer.getId(), workPermit);
            saveWorkman(array5, workPer.getId(), workPermit);
            saveWorkman(array6, workPer.getId(), workPermit);
            saveWorkman(array7, workPer.getId(), workPermit);
            saveWorkman(array8, workPer.getId(), workPermit);
			
			/**
			 * Fetch Employee details
			 */
			Optional<User> fetchEmpDetails = userRepository.findByEmployeeCode(workPermit.getRegBy());
			String EmpName=fetchEmpDetails.get().getEmployeeFname()+" "+fetchEmpDetails.get().getEmployeeLname();
			
			/**
			 * Fetch Contractor  Details
			 */
			Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findTopByWorkPermitIdOrderByContractorIdDesc(workPer.getId());
			String contractornm=fetchContractorDetails.get().getContractorName();

			/**
			 * Fetch Plant Hr Details
			 */
			Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(plantHeadId);
			String plantHrEmail=fetchPlantHeadEmail.map(User::getEmployeeEmail).orElse(null);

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

	}
	/**
	 * fetch all plant list
	 *
	 */
	@Override
	public Object getPlantList() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Object plantList = null;
		plantList = plantRepository.findAllWithHeads();
		if(plantList != null) {
			return plantList;
		}
		return null;
	}

	/** The plants an employee may raise work permits for (USER role in Login Access), by plant code. */
	@Override
	public List<Plant> getUserPlantList(long empCode) throws ApplicationException, Exception {
		Set<Long> allowed = plantApproverService.userPlantCodes(empCode);
		List<Plant> plants = new ArrayList<>();
		for (Plant plant : plantRepository.findAllWithHeads()) {
			try {
				if (plant.getPlantCode() != null && allowed.contains(Long.parseLong(plant.getPlantCode().trim()))) {
					plants.add(plant);
				}
			} catch (NumberFormatException e) {
				// A plant whose code is not a number cannot be in Login Access.
			}
		}
		return plants;
	}
	/**
	 * fetch basic details
	 */
	@Override
	public BasicDetailModel getBasicDetails() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		
		Optional<BasicDetailModel> basicDetailList = basicDetailsRepository.findByBasicdetailsts(1);
		return basicDetailList.orElse(null);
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
		pendingReqList =  ehsDao.getPermitsByStatus(status);
		if(pendingReqList != null) {
			return pendingReqList;
		}
		return null;
	}
	/**
	 * Viewer dashboard, from the employee's active new_ehs_login_access row(s):
	 *   ADMIN SETTINGS (role 1) -> every plant's permits;
	 *   VIEWER (role 2)         -> only the permits of the plants in that row (1001,1003,...);
	 *   neither                 -> nothing.
	 * Many viewers may share a plant: each just sees that plant's permits.
	 */
	@Override
	public Object getViewerPermitList(int status, long empCode) throws ApplicationException, Exception {
		Set<String> plantCodes = new TreeSet<>();
		for (NewLoginAccess access : newLoginAccessRepository.findByEmpCodeAndStatus(empCode, IAccessStatus.ACTIVE)) {
			List<Long> roles = access.roleIdList();
			if (roles.contains(INewRoleConstants.SUPER_ADMIN)) {
				return ehsDao.getPermitsByStatus(status);
			}
			if (roles.contains(INewRoleConstants.ADMIN)) {
				for (Long code : access.plantCodeList()) {
					plantCodes.add(String.valueOf(code));
				}
			}
		}
		return ehsDao.getPermitsByStatusAndPlantCodes(status, new ArrayList<>(plantCodes));
	}

	@Override
	public Object getAdminApproveRequestList(int status) throws ApplicationException, Exception {
		Object approveReqList = null;
		approveReqList =  ehsDao.getPermitsByStatus(status);
		if(approveReqList != null) {
			return approveReqList;
		}
		return null;
	}
	@Override
	public Object getAdminRejectRequestList(int status) throws ApplicationException, Exception {
		Object rejectReqList = null;
		rejectReqList =  ehsDao.getPermitsByStatus(status);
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
			
		// Still only for a plant where the requester has the USER role.
		plantApproverService.requireUserPlant(workPermit.getPlantId(), workPermit.getRegBy());
		// Same routing as a new request: it starts again from the first level that has an approver
		// (Approver-1, else Approver-2). Neither set = refused before anything changes.
		PlantApproverService.Route route = plantApproverService.requireRoute(workPermit.getPlantId(), workPermit.getRegBy());
		// The first approver; the mail code below is unchanged and reads it by its old name.
		Integer plantHeadId = route.approver;

		{
			Optional<WorkPermitAction> updateWorkActionStatus =workActionRepository.findByEhsIdAndEhsAction(workPermit.getId(),2);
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
			updateWorkPermitMaster.get().setPlantId(workPermit.getPlantId());
			updateWorkPermitMaster.get().setProactiveEque(workPermit.getProactiveEque());
			updateWorkPermitMaster.get().setSafetyPrecaution(workPermit.getSafetyPrecaution());
			updateWorkPermitMaster.get().setStartDate(workPermit.getStartDate());
			updateWorkPermitMaster.get().setStartTime(workPermit.getStartTime());
			updateWorkPermitMaster.get().setWorkPermitStatus(0);
			workRepository.save(updateWorkPermitMaster.get());
			
			Optional<ContractorModel> updateContractorMaster = contractorDetailsRepository.findTopByWorkPermitIdOrderByContractorIdDesc(workPermit.getId());
			updateContractorMaster.get().setContactNo(contactNo);
			updateContractorMaster.get().setContractorEmail(contractorEmail);
			updateContractorMaster.get().setContractorName(contractorName);
			contractorDetailsRepository.save(updateContractorMaster.get());
		
			// "Approver-X Skipped" rows, then the pending row for the first approver.
			plantApproverService.writeRoute(workPermit.getId(), workPermit.getRegBy(), route, workPermit.getRegDate(), workPermit.getRegTime());


			List<WorkMenModel> worMenAttdenceList = workMenRepository.findByWorkPermitIDOrderByIdAsc(workPermit.getId());
			int i=0;
			
			for(i=0;i<worMenAttdenceList.size();i++) {
				Optional<WorkMenModel> updateWorkMen = workMenRepository.findById(worMenAttdenceList.get(i).getId());
                if(i==0)
                {
                    updateWorkman(updateWorkMen.get(), array1);
                }
                if(i==1)
                {
                    updateWorkman(updateWorkMen.get(), array2);
                }
                if(i==2)
                {
                    updateWorkman(updateWorkMen.get(), array3);
                }
                if(i==3)
                {
                    updateWorkman(updateWorkMen.get(), array4);
                }
                if(i==4)
                {
                    updateWorkman(updateWorkMen.get(), array5);
                }
                if(i==5)
                {
                    updateWorkman(updateWorkMen.get(), array6);
                }
                if(i==6)
                {
                    updateWorkman(updateWorkMen.get(), array7);
                }
                if(i==7)
                {
                    updateWorkman(updateWorkMen.get(), array8);
                }
				
			}
			for(i=i;i<8;i++) {
                if(i==0 && hasWorkerData(array1))
                {
                    saveWorkman(array1, workPermit.getId(), workPermit);
                }
                if(i==1 && hasWorkerData(array2))
                {
                    saveWorkman(array2, workPermit.getId(), workPermit);
                }
                
                if(i==2 && hasWorkerData(array3))
                {
                    saveWorkman(array3, workPermit.getId(), workPermit);
                }
                
                if(i==3 && hasWorkerData(array4))
                {
                    saveWorkman(array4, workPermit.getId(), workPermit);
                }
                
                if(i==4 && hasWorkerData(array5))
                {
                    saveWorkman(array5, workPermit.getId(), workPermit);
                }
                
                if(i==5 && hasWorkerData(array6))
                {
                    saveWorkman(array6, workPermit.getId(), workPermit);
                }
                
                if(i==6 && hasWorkerData(array7))
                {
                    saveWorkman(array7, workPermit.getId(), workPermit);
                }
                
                if(i==7 && hasWorkerData(array8))
                {
                    saveWorkman(array8, workPermit.getId(), workPermit);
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
			Optional<ContractorModel> fetchContractorDetails = contractorDetailsRepository.findTopByWorkPermitIdOrderByContractorIdDesc(workPermit.getId());
			String contractornm=fetchContractorDetails.get().getContractorName();
			
			/**
			 * Fetch Plant Hr Details
			 */
			Optional<User> fetchPlantHeadEmail = userRepository.findByEmployeeCode(plantHeadId);
			String plantHrEmail=fetchPlantHeadEmail.map(User::getEmployeeEmail).orElse(null);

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

	}
	@Override
	public List<WorkPermitListDTO> securityWorkPermitReqList(int status, String plant_code)
			throws ApplicationException, Exception {
		Optional<Plant> getPlantName=plantRepository.findByPlantCode(plant_code);
		List<Long> ids = new ArrayList<>();
		for (Number id : workRepository.findIdsByWorkPermitStatusAndPlantIdAndRecentStartDate(status,(int)getPlantName.get().getPlantId())) {
			ids.add(id.longValue());
		}
		return ehsDao.getPermitsByIds(ids);
	}
	
}
