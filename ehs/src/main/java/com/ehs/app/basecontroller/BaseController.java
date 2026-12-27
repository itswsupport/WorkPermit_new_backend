package com.ehs.app.basecontroller;

import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.exception.ApplicationException;


public class BaseController 
{
	/**
	 * Controller for Defining some basic Operations which will be accessible to all
	 * Controllers All Module Controllers need to Extend this BaseController
	 * 
	 * @author Vishnu
	 *
	 */
	public ResponseEntity<BaseResponseBO> getResponseModel(Object responseObject, int status_code, String msgText, String username) {
		BaseResponseBO baseResponseModel = new BaseResponseBO();
		baseResponseModel.setResponse(responseObject);
		baseResponseModel.setMessage(msgText);
		baseResponseModel.setStatus_code(status_code);;
        //baseResponseModel.setIterabevaluaionListle(iterableObject);
		return new ResponseEntity<BaseResponseBO>(baseResponseModel, HttpStatus.OK);
	}

	/**
	 * An ApplicationException is an expected refusal (already exists, not assigned, missing
	 * field ...) whose message goes back to the screen. It is logged as ONE line, not a stack
	 * trace; unexpected errors (catch Exception) still print their full stack trace.
	 */
	protected void logRefusal(ApplicationException e) {
		LoggerFactory.getLogger(getClass()).warn("Refused [{}]: {}", e.getCode(), e.getMessage());
	}

}
