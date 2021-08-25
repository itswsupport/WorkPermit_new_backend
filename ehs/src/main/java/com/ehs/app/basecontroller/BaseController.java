package com.ehs.app.basecontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ehs.app.bo.BaseResponseBO;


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
	
	
}
