package com.ehs.app.service;

import com.ehs.app.exception.ApplicationException;


public interface IMailService {

	public void sendMail(String to, String cc,String[] mailIds, String msgBody, String msgSubject)throws ApplicationException, Exception;
}
