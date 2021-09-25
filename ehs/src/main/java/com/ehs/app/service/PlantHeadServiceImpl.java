package com.ehs.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ehs.app.baseservice.BaseService;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.WorkPermitAction;
import com.ehs.app.model.WorkPermitModel;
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
			Optional<WorkPermitAction> updateWorkActionStatus = workActionRepository.findByEhsIdAndEhsAction(workPermitAction.getEhsId(),0);
			updateWorkActionStatus.get().setEhsActionDate(workPermitAction.getEhsActionDate());
			updateWorkActionStatus.get().setEhsActionTime(workPermitAction.getEhsActionTime());
			updateWorkActionStatus.get().setEhsAction(workPermitAction.getEhsAction());
			updateWorkActionStatus.get().setEhsComment(workPermitAction.getEhsComment());
			workActionRepository.save(updateWorkActionStatus.get());
			
			Optional<WorkPermitModel> updateWorkPermitStatus = workPermitRepository.findById(workPermitAction.getEhsId());
			updateWorkPermitStatus.get().setWorkPermitStatus(workPermitAction.getEhsAction());
			workPermitRepository.save(updateWorkPermitStatus.get());
		
	}

}
