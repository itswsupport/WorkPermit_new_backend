package com.ehs.app.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ehs.app.baseservice.BaseService;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.WorkPermitModel;
import com.ehs.app.repository.PlantModelRepository;
import com.ehs.app.repository.WorkMenRepository;
import com.ehs.app.repository.WorkPermitRepository;


@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class WorkPermitImpl extends BaseService implements IWorkPermitService
{
	@Autowired
	WorkPermitRepository workRepository;
	@Autowired
	PlantModelRepository plantRepository;
	@Autowired
	WorkMenRepository workMenRepository;

	@Override
	public void insertWorkDetails(WorkPermitModel workPermit, int workmenName, long workmenInsuranceNo) throws ApplicationException, Exception
	{
		// TODO Auto-generated method stub
		workRepository.save(workPermit);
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
	

//	@Override
//	public void updateWorkDetails(WorkPermitModel workPermit) throws ApplicationException, Exception {
//		// TODO Auto-generated method stub
//		WorkPermitModel existwork = workRepository.findById(workPermit.getId()).get();
//		existwork.setContractorName(workPermit.getContractorName());
//		existwork.setContactNo(workPermit.getContactNo());
//
//		workRepository.save(existwork);
//		
//	}
//	/**
//	 * workpermit Find By Id
//	 */
//
//	@Override
//	public WorkPermitModel getWorkPermitDetails(long id) throws ApplicationException, Exception {
//		Optional<WorkPermitModel> workDetails = workRepository.findById(id);
//		if(!workDetails.isPresent())
//			throw new ApplicationException(IResponseCode.DATA_NOT_FOUND, IResponseMessage.DATA_NOT_FOUND);
//		return workDetails.get();
//	}

	


}
