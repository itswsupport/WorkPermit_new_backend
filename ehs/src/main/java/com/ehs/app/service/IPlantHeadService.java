package com.ehs.app.service;

import java.util.List;

import com.ehs.app.dto.WorkPermitActionDTO;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.WorkPermitAction;

public interface IPlantHeadService {

	List<WorkPermitActionDTO> getPlantHeadPendingList(int ehs_action , long ehs_action_autho, long ehs_autho_level)throws ApplicationException, Exception;

	Object fetchworkPermitHistory(long work_id)throws ApplicationException, Exception;

	void updatePlantHeadAction(WorkPermitAction workPermitAction)throws ApplicationException, Exception;

	void updateSeftyOfficerAction(WorkPermitAction workPermitAction)throws ApplicationException, Exception;

}
