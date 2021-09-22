package com.ehs.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ehs.app.baseservice.BaseService;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.repository.PlantHeadActionRepository;

@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class PlantHeadServiceImpl extends BaseService implements IPlantHeadService {

	@Autowired
	PlantHeadActionRepository plantHeadActionRepository;
	
	@Override
	public Object getPlantHeadPendingList(int ehs_action,long ehs_action_autho) throws ApplicationException, Exception {
		
		List<WorkPermitAction> PendingList= (List<WorkPermitAction>) plantHeadActionRepository.findByEhsActionAndEhsActionAuthoId(ehs_action,ehs_action_autho);
		return PendingList;
	}

}
