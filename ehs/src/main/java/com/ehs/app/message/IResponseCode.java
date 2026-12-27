package com.ehs.app.message;

public interface IResponseCode {
	
	/**
	 * HTTP Status Codes
	 */
	int SUCCESS = 200;
	int DATA_NOT_FOUND = 204;
	int UNAUTHORIZED = 401;
	int SERVER_ERROR = 501;

	/**
	 * Custom Status Codes
	 */
	int EXISTING_ENTITY = 1001;
	int INVALID_ENTITY = 1002;
	int INVALID_STATUS = 1003;
	int INVALID_DATA = 1004;
	int USER_NOT_FOUND = 1005;
	int USER_ALREADY_DELETED = 1006;
	int LOGGER_NOT_FOUND = 1007;
	int EXPLODER_NOT_FOUND = 1008;
	int SITE_NOT_FOUND=1009;
	int ALREADY_ACTIVE = 1010;
	int INVALID_TOKEN = 1011;
	int INVALID_DEVICEID = 1012;
	int EXCEED_BUDGET_LIMIT_CODE = 1013;
	int SET_REPORTING_LEVEL_CORRECTLY = 1014;
	int PLANT_HEAD_NOT_SET = 1015;
	int SAFETY_OFFICER_NOT_SET = 1016;
	/** Login Access: the plant already has an active PLANT HEAD / SAFETY OFFICER. */
	int APPROVER_ALREADY_ASSIGNED = 1017;
	/** Neither Approver-1 nor Approver-2 is assigned for the plant: the request cannot be sent. */
	int NO_APPROVER_SET = 1018;
	/** Login refused: the employee has no active row in new_ehs_login_access. */
	int NO_LOGIN_ACCESS = 1019;
	/** Raise / re-submit refused: the employee has no USER role for the permit's plant. */
	int PLANT_NOT_ALLOWED = 1020;

	

}
