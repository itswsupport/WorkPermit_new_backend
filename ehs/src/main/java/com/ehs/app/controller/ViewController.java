package com.ehs.app.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ehs.app.constants.EhsConstants;

@Controller
public class ViewController {
	
	@RequestMapping(value = "/home")
	public String home() {
		return "home";
	}

	@RequestMapping(value = "/ehs_login_check")
	public String viewloginCheck() {
		return "login_check";
	}
	//User 
	@RequestMapping(value= "/workPermitForm")
	public String workPermitForm()
	{
		return "workPermitForm";
	}
	//User 
	@RequestMapping(value= "/workPermitView")
	public String workPermitView()
	{
		return "workPermitView";
	}
	//User 
	@RequestMapping(value= "/ehs_UserDashboard")
	public String ehs_UserDashboard()
	{
		return "ehs_UserDashboard";
	}
	//User 
	@RequestMapping(value= "/ehs_userPendingReqTbl")
	public String ehs_userPendingReqTbl()
	{
		return "ehs_userPendingReqTbl";
	}
	//User 
	@RequestMapping(value= "/ehs_userApproveReqTbl")
	public String ehs_userApproveReqTbl()
	{
		return "ehs_userApproveReqTbl";
	}
	//User 
	@RequestMapping(value= "/ehs_userRejectedReqTbl")
	public String ehs_userRejectedReqTbl()
	{
		return "ehs_userRejectedReqTbl";
	}
	//WorkPermit view
	@RequestMapping(value= "/workPermitPendingView")
	public String workPermitPendingView()
	{
		return "workPermitPendingView";
	}
	//WorkPermit view
	@RequestMapping(value= "/workPermitPrintView")
	public String workPermitPrintView()
	{
		return "workPermitPrintView";
	}
	//plant HEAD Dashboard 
	@RequestMapping(value= "/plantHead_Dashboard")  
	public String plantHead_Dashboard()
	{
		return "plantHead_Dashboard";
	}
	//plant HEAD Pending View
	@RequestMapping(value= "/plantHeadPendingView")  
	public String plant_head_pending_view()
	{
		return "plant_head_pending_view";
	}
	//plant HEAD Pending View
	@RequestMapping(value= "/adminDashboard")  
	public String admin_dashboard()
	{
		return "admin_dashboard";
	}
	
	@RequestMapping(value = "/access_denied")
	public String viewAccessDenied() {
		return "access_denied";
	}
	
	@RequestMapping(value = "/workPermitUserApproveView")
	public String workPermitUserApproveView() {
		return "workPermitUserApproveView";
	}
	
	@RequestMapping(value = "/print_view")
	public String sendContractorEmail() {
		return "sendContractorEmail";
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
