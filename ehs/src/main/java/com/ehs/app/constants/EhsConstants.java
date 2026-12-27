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
	/** ehs_action of an "Approver-X Skipped" history row (no approver for that level). */
	public int ACTION_SKIPPED = 5;

	public interface IURLConstants{
		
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
		String COMPANY = "/company";
		String PLANT_MASTER = "/plant_master";
		String NEW_ROLE = "/new_role";
		String NEW_LOGIN_ACCESS = "/new_login_access";
		String LOGINACCESSBYID = "/loginAccessById";
		String WORK_PERMIT = "/work_permit";
		String FILE = "/file";
		String UPLOAD = "/upload";
		String MAIL = "/mail";
		String SEFTYOFFICERACTION = "/sefty_officer_action";
		String SECURITY_REQUEST = "/security_request";
		
	}
	/** The fixed ids of new_ehs_role (see db/new_ehs_login_access.sql). */
	public interface INewRoleConstants{
		long SUPER_ADMIN = 1;
		long ADMIN = 2;
		long MD = 3;
		long PLANT_HEAD = 4;
		long SAFETY_OFFICER = 5;
		/**
		 * USER (2026-12-27; was SECURITY): may raise work permits, only for the plants of the
		 * Login Access row(s) that give this role.
		 */
		long USER_ROLE = 6;
		/** Old name of id 6, kept so nothing that still reads it breaks. */
		long SECURITY = USER_ROLE;
		/** The key login sends for role 6. */
		String USER = "USER";
	}
	/** new_ehs_login_access.status. A deleted row is kept (-1) but no longer used or listed. */
	public interface IAccessStatus{
		int ACTIVE = 1;
		int INACTIVE = 0;
		int DELETED = -1;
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
