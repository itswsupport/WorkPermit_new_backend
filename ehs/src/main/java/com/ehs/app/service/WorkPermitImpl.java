package com.ehs.app.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ehs.app.baseservice.BaseService;
import com.ehs.app.dao.EhsDao;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.repository.PlantRepository;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.AllHeadPlantMaster;
import com.ehs.app.model.BasicDetailModel;
import com.ehs.app.model.ContractorModel;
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
	EhsDao ehsDao;
	
	@Override
	public void insertWorkDetails(WorkPermitModel workPermit, String contactNo, String contractorName, String contractorEmail) throws ApplicationException, Exception
	{
		WorkPermitModel workPer = workRepository.save(workPermit);
		
		
		ContractorModel contractorModel = new ContractorModel();
		contractorModel.setContactNo(contactNo);
		contractorModel.setContractorEmail(contractorEmail);
		contractorModel.setContractorName(contractorName);
		//contractorModel.setRegBy(workPermit.getRegBy());
		contractorModel.setRegDate(workPermit.getRegDate());
		contractorModel.setRegTime(workPermit.getRegTime());
		contractorModel.setWorkPermitId(workPer.getId());
		contractorDetailsRepository.save(contractorModel);
		
		WorkPermitAction action = new WorkPermitAction();
		action.setEhsId(workPer.getId());
		action.setEmpCode(workPer.getRegBy());
		
		AllHeadPlantMaster allHeadPlantMaster = allHeadPlantRepository.findByPlantId(workPermit.getPlantId());
		if(allHeadPlantMaster!=null) {
		action.setEhsActionAuthoId(allHeadPlantMaster.getPlantHeadId());
		}else {
			throw new ApplicationException(IResponseCode.PLANT_HEAD_NOT_SET, IResponseMessage.PLANT_HEAD_NOT_SET);	
		}
			action.setEhsAction(0);
		action.setEhsActionDate(workPer.getRegDate());
		action.setEhsActionTime(workPer.getRegTime());
		System.out.println("saved data..");
		workActionRepository.save(action);		
		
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

}
