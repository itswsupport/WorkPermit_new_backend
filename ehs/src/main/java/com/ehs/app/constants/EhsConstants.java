package com.ehs.app.constants;

public interface EhsConstants {

	public int STATUS_ACTIVE = 1;
	public int STATUS_INACTIVE = 0;
	public int VALUE_ONE = 1;
	public int VALUE_ZERO=0;
	public int DEFAULT = -1;
    public String STATUS="status";
	
	public int APPROVED = 1;
	public int REJECTED = 2;
	
	public interface IURLConstants{
		
//		public String HOME = "/home";
//		String LOGIN_CHECK = "/ehs_login_check";
//		String WORKPERMITFORM = "/workPermitForm";
//		String WORKPERMITVIEW = "/workPermitView";
//		String USERDASHBOARD2 = "/ehs_UserDashboard"; 
//		String USERPENDINGREQTBL = "/ehs_userPendingReqTbl"; 
//		String USERAPPROVEREQTBL = "/ehs_userApproveReqTbl";
//		String USERREJECTEDREQTBL = "/ehs_userRejectedReqTbl";
		//String WORKPERMITPENDINGVIEW = "/workPermitPendingView";
		//String PLANTHEAD = "/plantHead_Dashboard";
//		public String PLANTHEADPENDINGVIEW = "plantHeadPendingView";
//		public String ACCESS_DENIED = "access_denied";
//		public String WORKPERIMITUSERAPPROVEVIEW = "/workPermitUserApproveView";
//		public String SENDCONTRACTOREMAIL = "/print_view";
		
		public String HOME = "/home";
		String LOGIN_CHECK = "/ehs_login_check";
		String WORKPERMITFORM = "/workPermitForm";
		String WORKPERMITVIEW = "/workPermitView";
		String PLANTHR = "/plantHR_Dashboard";
		String MAINTENANCE = "/maintenanceHeadDashboard";
		String USERDASHBOARD2 = "/ehs_UserDashboard"; 
		String USERPENDINGREQTBL = "/ehs_userPendingReqTbl"; 
		String USERAPPROVEREQTBL = "/ehs_userApproveReqTbl";
		String USERREJECTEDREQTBL = "/ehs_userRejectedReqTbl";
		
		String WORKPERMITPENDINGVIEW = "/workPermitPendingView";
		String WORKPERMITPRINTVIEW = "/workPermitPrintView";
		String PLANTHEAD = "/plantHead_Dashboard";
		String SETTING = "/workPermitSetting";
		public String PLANTHEADPENDINGVIEW = "plantHeadPendingView";
		public String ADMINDASHBOARD = "adminDashboard";
		public String ACCESS_DENIED = "access_denied";
		public String CONTRACTORPRINTVIEW = "/contractor_print_view";
		public String USERAPPROVEDVIEW = "/ehs_userApproveView";
	}
	public interface IMappingConstants
	{
		String LOGIN = "/login";
		String LOGOUT = "/logout";
		public String SAVE = "/save";
		public String LIST = "/list";
		String PLANT = "/plant";
		String EMPLOYEE = "/employee";
		String UPDATE = "/update";
		String DELETE = "/delete";
		String WORKPERMIT = "/workpermit";
		String ATTENDENCE = "/attendence";
		String SETTING = "/setting";
		String DEPT = "/dept";
		String REPORTING_LEVEL = "/reporting_level";
		String BASICDETAIL = "/basicdetail";
		String WORKPERMITDETAILS = "/workPermitDetails";
		String USER_PENDING_REQUEST = "/user_pending_request";
		String Admin_PENDING_REQUEST = "/admin_pending_request";
		String Admin_APPROVE_REQUEST = "/admin_approve_request";
		String Admin_REJECT_REQUEST = "/admin_reject_request";
		String PLANTHEADPENDING = "/plant_head_pending";
		String WORKHISTORY = "/work_permit_history";
		String PLANTHEADACTION = "/plant_head_action";
		String WORKERATTENDANCE = "/workerAttendance";
		String PIA_CHART_COUNT = "/pia_chart_count";
		String WORKPERMITACCESS = "/workPermitAccess";
		String EMP = "/emp";
		String ROLES = "/roles";
		String LOGINACCESSBYID = "/loginAccessById";
		String WORK_PERMIT = "/work_permit";
		String FILE = "/file";
		String UPLOAD = "/upload";
		String MAIL = "/mail";
		
	}
	public interface ISecurityConstants{
		Object PASSWORD = "Test@1234";
	}
	public interface IRequestParamConstants{
		 public String PAGE = "page";
		 public String LIMIT = "limit";	
	}
	public interface IFileConstants{

		String UPLOAD_PATH_COSTING_QUOTATION = "/upload/ehs/closerAttachment";
		
	}
}
