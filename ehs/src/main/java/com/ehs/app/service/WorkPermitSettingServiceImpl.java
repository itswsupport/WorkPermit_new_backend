package com.ehs.app.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ehs.app.baseservice.BaseService;
import com.ehs.app.dao.EhsDao;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.login.model.Role;
import com.ehs.app.login.model.User;
import com.ehs.app.login.repository.RoleRepository;
import com.ehs.app.login.repository.UserRepository;
import com.ehs.app.model.WorkPermitAccess;
import com.ehs.app.repository.WorkPermitSettingRepository;
@EnableAsync
@Service
@Transactional(rollbackFor = {ApplicationException.class, Exception.class })
public class WorkPermitSettingServiceImpl extends BaseService implements IWorkPermitSettingService {

	@Autowired
	WorkPermitSettingRepository workPermitSettingRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	EhsDao ehsDao;
	
	@Autowired
	RoleRepository roleRepository;
	

	@Override
	public Object getWorkPermitAccessList() throws ApplicationException, Exception {
		List<WorkPermitAccess> accessList = workPermitSettingRepository.findAll();
		return accessList;
	}

	@Override
	public Object getEmployeeList() throws ApplicationException, Exception {
		List<User> employeeList = (List<User>) ehsDao.getEmployeeList();
		return employeeList;
	}

	@Override
	public Object getRolesList() throws ApplicationException, Exception {
		List<Role> empRolesList = roleRepository.findAll();
		return empRolesList;
	}

	@Override
	public void insertWorkPermitLoginAccess(WorkPermitAccess workPermitAccess) throws ApplicationException, Exception {
		workPermitSettingRepository.save(workPermitAccess);
	}

	@Override
	public Object fetchLoginAccessById(long id) throws ApplicationException, Exception {
		Optional<WorkPermitAccess> fetchLoginAccessById = workPermitSettingRepository.findById(id);
		return fetchLoginAccessById.get();
	}

	@Override
	public void updateLoginAccess(WorkPermitAccess workPermitAccess) throws ApplicationException, Exception {
		Optional<WorkPermitAccess> existLoginAccess = workPermitSettingRepository.findById(workPermitAccess.getId());
		existLoginAccess.get().setId(workPermitAccess.getId()); 
		existLoginAccess.get().setEmpCode(workPermitAccess.getEmpCode()); 
		existLoginAccess.get().setRoleId(workPermitAccess.getRoleId()); 
		workPermitSettingRepository.save(existLoginAccess.get());
	}

	@Override
	public void deleteReportingLevel(long id) throws ApplicationException, Exception {
		workPermitSettingRepository.deleteById(id);
		
	}


}
