package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.BasicDetailModel;
import com.ehs.app.model.WorkPermitModel;

public interface IWorkPermitService 
{

	void insertWorkDetails(WorkPermitModel workPermit, String contactNo, String contractorName, String contractorEmail)throws ApplicationException, Exception;

	Object getPlantList()throws ApplicationException, Exception;

	BasicDetailModel getBasicDetails()throws ApplicationException, Exception;

	WorkPermitModel fetchworkDetails(long work_id)throws ApplicationException, Exception;

	Object getUserPendingRequestList(int status, long emp_code)throws ApplicationException, Exception;

}
