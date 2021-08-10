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
		public String HOME = "/home";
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
	}
}
