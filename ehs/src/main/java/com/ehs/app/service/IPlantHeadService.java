package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.WorkPermitAction;

public interface IPlantHeadService {

	Object getPlantHeadPendingList(int ehs_action , long ehs_action_autho)throws ApplicationException, Exception;

	Object fetchworkPermitHistory(long work_id)throws ApplicationException, Exception;

	void updatePlantHeadAction(WorkPermitAction workPermitAction)throws ApplicationException, Exception;

}
