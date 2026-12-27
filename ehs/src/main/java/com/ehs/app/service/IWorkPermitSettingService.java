package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.NewLoginAccess;
import com.ehs.app.model.WorkPermitAccess;

public interface IWorkPermitSettingService {

	Object getWorkPermitAccessList()throws ApplicationException, Exception;

	Object getEmployeeList()throws ApplicationException, Exception;

	Object getRolesList()throws ApplicationException, Exception;

	Object getCompanyList()throws ApplicationException, Exception;

	Object getPlantMasterList()throws ApplicationException, Exception;

	Object getNewRoleList()throws ApplicationException, Exception;

	Object getAllNewRoleList()throws ApplicationException, Exception;

	void saveNewRole(String role, String description)throws ApplicationException, Exception;

	void updateNewRole(long id, String role, String description)throws ApplicationException, Exception;

	void deleteNewRole(long id)throws ApplicationException, Exception;

	void setNewRoleStatus(long id, int status)throws ApplicationException, Exception;

	Object getNewLoginAccessList()throws ApplicationException, Exception;

	void saveNewLoginAccess(NewLoginAccess access)throws ApplicationException, Exception;

	int saveNewLoginAccessMultiple(java.util.List<Long> plantCodes, java.util.List<Long> roleIds, Long empCode, Long regBy)throws ApplicationException, Exception;

	void updateNewLoginAccess(NewLoginAccess changes)throws ApplicationException, Exception;

	int updateNewLoginAccessMultiple(Long id, java.util.List<Long> plantCodes, java.util.List<Long> roleIds, Long empCode, Long regBy)throws ApplicationException, Exception;

	void setNewLoginAccessStatus(long id, int status)throws ApplicationException, Exception;

	void deleteNewLoginAccess(long id)throws ApplicationException, Exception;

	void insertWorkPermitLoginAccess(WorkPermitAccess workPermitAccess)throws ApplicationException, Exception;

	Object fetchLoginAccessById(long id)throws ApplicationException, Exception;

	void updateLoginAccess(WorkPermitAccess workPermitAccess)throws ApplicationException, Exception;

	void deleteReportingLevel(long id)throws ApplicationException, Exception;


}
