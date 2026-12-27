package com.ehs.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.ehs.app.dto.WorkPermitListDTO;
import com.ehs.app.exception.ApplicationException;
import com.ehs.app.model.BasicDetailModel;
import com.ehs.app.model.WorkMenModel;
import com.ehs.app.model.WorkPermitModel;

public interface IWorkPermitService 
{

	void insertWorkDetails(WorkPermitModel workPermit, String contactNo, String contractorName, String contractorEmail,List<String> array1,List<String> array2,List<String> array3,List<String> array4,List<String> array5,List<String> array6,List<String> array7,List<String> array8)throws ApplicationException, Exception;

	Object getPlantList()throws ApplicationException, Exception;

	/** Plants the employee may raise work permits for (USER role in Login Access). */
	java.util.List<com.ehs.app.login.model.Plant> getUserPlantList(long empCode) throws ApplicationException, Exception;

	BasicDetailModel getBasicDetails()throws ApplicationException, Exception;

	WorkPermitModel fetchworkDetails(long work_id)throws ApplicationException, Exception;

	Object getUserPendingRequestList(int status, long emp_code)throws ApplicationException, Exception;

	Object getAdminPendingRequestList(int status)throws ApplicationException, Exception;

	/** The Viewer dashboard list for one employee: all plants for ADMIN SETTINGS, only their own plants for VIEWER. */
	Object getViewerPermitList(int status, long empCode) throws ApplicationException, Exception;

	Object getAdminApproveRequestList(int status)throws ApplicationException, Exception;

	Object getAdminRejectRequestList(int status)throws ApplicationException, Exception;

	void updateWorkMenAttedance(WorkMenModel workMenModel)throws ApplicationException, Exception;

	WorkMenModel fetchWorkMenAttendanceById(long id)throws ApplicationException, Exception;

	Object getPiaChartCount(long emp_code)throws ApplicationException, Exception;

	void deleteWorkPermitFileData(long workPermitId)throws ApplicationException, Exception;

	void uploadWorkPermitFile(MultipartFile attachmentFile, WorkPermitModel workPermitModel)throws ApplicationException, Exception;

	void updateWorkPermitData(long workPermitId,WorkPermitModel workPermitmodel)throws ApplicationException, Exception;

	void workPermitMailSend()throws ApplicationException, Exception;

	void updateWorkPermit(WorkPermitModel workPermit, String contactNo, String contractorName, String contractorEmail,
			String comment, List<String> array1, List<String> array2, List<String> array3, List<String> array4,
			List<String> array5, List<String> array6, List<String> array7, List<String> array8)throws ApplicationException, Exception;

	List<WorkPermitListDTO> securityWorkPermitReqList(int status, String plant_code)throws ApplicationException, Exception;

}
