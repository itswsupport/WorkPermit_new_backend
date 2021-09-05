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

	public void insertWorkDetails(WorkPermitModel workPermit) throws ApplicationException, Exception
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

}
