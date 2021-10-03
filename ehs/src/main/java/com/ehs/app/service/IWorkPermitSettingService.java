package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.WorkPermitAccess;

public interface IWorkPermitSettingService {

	Object getWorkPermitAccessList()throws ApplicationException, Exception;

	Object getEmployeeList()throws ApplicationException, Exception;

	Object getRolesList()throws ApplicationException, Exception;

	void insertWorkPermitLoginAccess(WorkPermitAccess workPermitAccess)throws ApplicationException, Exception;

	Object fetchLoginAccessById(long id)throws ApplicationException, Exception;

	void updateLoginAccess(WorkPermitAccess workPermitAccess)throws ApplicationException, Exception;

	void deleteReportingLevel(long id)throws ApplicationException, Exception;


}
