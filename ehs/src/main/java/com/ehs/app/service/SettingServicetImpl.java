package com.ehs.app.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ehs.app.baseservice.BaseService;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.repository.DepartmentRepository;
import com.ehs.app.message.IResponseCode;
import com.ehs.app.message.IResponseMessage;
import com.ehs.app.model.SettingModel;
import com.ehs.app.repository.EmployeeRepository;
import com.ehs.app.repository.PlantModelRepository;
import com.ehs.app.repository.SettingRepository;

@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class SettingServicetImpl extends BaseService implements ISettingService
{
	@Autowired
	SettingRepository settingRepository;
	@Autowired
	PlantModelRepository plantRepository;
	@Autowired
	DepartmentRepository deptRepoditory;
	@Autowired
	EmployeeRepository empRepoditory;
	
	public void insertRepotingLevelDetails(SettingModel setting) throws ApplicationException, Exception 
	{
		// TODO Auto-generated method stub
		settingRepository.save(setting);
		
	}
	/**
	 * fetch all plant list
	 *
	 */
	
	@Override
	public Object getPlantList() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Object plantList = null;
		plantList = plantRepository.findAll();
		if(plantList != null) {
			return plantList;
		}
		return null;
	}
	@Override
	public Object getDeptList() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Object deptList = null;
		deptList = deptRepoditory.findAll();
		if(deptList != null) {
			return deptList;
		}
		return null;
	}
	@Override
	public Object allEmpList() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Object empList=null;
		empList=settingRepository.findAll();
		if(empList != null) {
			return empList;
		}
		return null;
	}
	@Override
	public Object getEmployeeList() throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Object selectEmpList=null;
		selectEmpList=empRepoditory.findAll();
		if(selectEmpList != null) {
			return selectEmpList;
		}
		return null;
	}
	@Override
	public SettingModel getReportingLevelById(long id) throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		Optional<SettingModel> positionDetails = settingRepository.findById(id);
		if(!positionDetails.isPresent())
			throw new ApplicationException(IResponseCode.DATA_NOT_FOUND, IResponseMessage.DATA_NOT_FOUND);
		return positionDetails.get();
	}
	@Override
	public void updateReportingLevelDetails(SettingModel setting) throws ApplicationException, Exception {
		// TODO Auto-generated method stub
		SettingModel existwork = settingRepository.findById(setting.getReportingId()).get();
		existwork.setPlant(setting.getPlant());
		existwork.setDept(setting.getDept());
		existwork.setEmpId(setting.getEmpId());
		existwork.setAuthId(setting.getAuthId());
		existwork.setAuthLevel(setting.getAuthLevel());
		settingRepository.save(existwork);
	}
	@Override
	public void deleteReportingLevelById(long id) throws ApplicationException, Exception {
		settingRepository.deleteByReportingId(id);
	}
	
	
}