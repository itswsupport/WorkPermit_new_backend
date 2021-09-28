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
	//plant HEAD Pending View
	@RequestMapping(value= EhsConstants.IURLConstants.PLANTHEADPENDINGVIEW)  
	public String plant_head_pending_view()
	{
		return "plant_head_pending_view";
	}
	//plant HEAD Pending View
	@RequestMapping(value= EhsConstants.IURLConstants.ADMINDASHBOARD)  
	public String admin_dashboard()
	{
		return "admin_dashboard";
	}
	
	@RequestMapping(value = EhsConstants.IURLConstants.ACCESS_DENIED)
	public String viewAccessDenied() {
		return "access_denied";
	}
	
	@RequestMapping(value = EhsConstants.IURLConstants.CONTRACTORPRINTVIEW)
	public String viewContractorPrint() {
		return "contractor_print_view";
	}
	@RequestMapping(value= EhsConstants.IURLConstants.USERAPPROVEDVIEW)
	public String userApprovedView()
	{
		return "ehs_userApproveView";
	}

}
