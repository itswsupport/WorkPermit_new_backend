package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;

public interface IPlantHeadService {

	Object getPlantHeadPendingList(int ehs_action , long ehs_action_autho)throws ApplicationException, Exception;

}
