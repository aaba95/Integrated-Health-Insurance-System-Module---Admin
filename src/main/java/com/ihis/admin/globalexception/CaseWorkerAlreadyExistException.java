package com.ihis.admin.globalexception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class CaseWorkerAlreadyExistException extends RuntimeException{

	public CaseWorkerAlreadyExistException(String msg) {
		super(msg);
	}
}
