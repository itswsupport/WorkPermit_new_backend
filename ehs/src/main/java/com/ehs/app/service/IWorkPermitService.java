package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.WorkPermitModel;

public interface IWorkPermitService 
{

	void insertWorkDetails(WorkPermitModel workPermit)throws ApplicationException, Exception;

	Object getPlantList()throws ApplicationException, Exception;



}
