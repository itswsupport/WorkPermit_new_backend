package com.ehs.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ehs.app.constants.EhsConstants;

@Controller
public class ViewController {
	
	@RequestMapping(value = EhsConstants.IURLConstants.HOME)
	public String home() {
		return "home";
	}

	@RequestMapping(value = EhsConstants.IURLConstants.LOGIN_CHECK)
	public String viewloginCheck() {
		return "login_check";
	}
	//User 
			@RequestMapping(value= EhsConstants.IURLConstants.WORKPERMITFORM)
			public String workPermitForm()
			{
				return "workPermitForm";
			}
		//User 
		@RequestMapping(value= EhsConstants.IURLConstants.WORKPERMITVIEW)
		public String workPermitView()
		{
			return "workPermitView";
		}
		//Maintenance head dashboard
		@RequestMapping(value= EhsConstants.IURLConstants.MAINTENANCE)
		public String maintenanceHeadDashboard()
		{
			return "maintenanceHeadDashboard";
		}
		//User 
		@RequestMapping(value= EhsConstants.IURLConstants.PLANTHR)
		public String plantHR_Dashboard()
		{
			return "plantHR_Dashboard";
		}
		//User 
			@RequestMapping(value= EhsConstants.IURLConstants.USERDASHBOARD2)
			public String ehs_UserDashboard()
			{
				return "ehs_UserDashboard";
			}
			//User 
			@RequestMapping(value= EhsConstants.IURLConstants.USERPENDINGREQTBL)
			public String ehs_userPendingReqTbl()
			{
				return "ehs_userPendingReqTbl";
			}
			//User 
			@RequestMapping(value= EhsConstants.IURLConstants.USERAPPROVEREQTBL)
			public String ehs_userApproveReqTbl()
			{
				return "ehs_userApproveReqTbl";
			}
			//User 
			@RequestMapping(value= EhsConstants.IURLConstants.USERREJECTEDREQTBL)
			public String ehs_userRejectedReqTbl()
			{
				return "ehs_userRejectedReqTbl";
			}
			//WorkPermit view
			@RequestMapping(value= EhsConstants.IURLConstants.WORKPERMITPENDINGVIEW)
			public String workPermitPendingView()
			{
					return "workPermitPendingView";
			}
			//WorkPermit view
			@RequestMapping(value= EhsConstants.IURLConstants.WORKPERMITPRINTVIEW)
			public String workPermitPrintView()
			{
				return "workPermitPrintView";
			}
			//plant HEAD Dashboard 
			@RequestMapping(value= EhsConstants.IURLConstants.PLANTHEAD)  
			public String plantHead_Dashboard()
			{
				return "plantHead_Dashboard";
			}
			//WorkPermit view
			@RequestMapping(value= EhsConstants.IURLConstants.SETTING)
			public String workPermitSetting()
			{
				return "workPermitSetting";
			}
			
			@RequestMapping(value= EhsConstants.IURLConstants.WORKPERMITREPORT)
			public String workPermitReport()
			{
				return "workPermitReport";
			}
}
