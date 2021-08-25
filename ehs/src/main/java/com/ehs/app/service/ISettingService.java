package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.SettingModel;

public interface ISettingService 
{

	void insertRepotingLevelDetails(SettingModel setting)throws ApplicationException, Exception;

	/**
	 * fetch all plant list
	 *
	 */
	Object getPlantList() throws ApplicationException, Exception;

	Object getDeptList() throws ApplicationException, Exception;

	Object allEmpList()throws ApplicationException, Exception;

	Object getEmployeeList()throws ApplicationException, Exception;

	SettingModel getReportingLevelById(long id)throws ApplicationException, Exception;

	void updateReportingLevelDetails(SettingModel setting)throws ApplicationException, Exception;

	void deleteReportingLevelById(long id)throws ApplicationException, Exception;

}
