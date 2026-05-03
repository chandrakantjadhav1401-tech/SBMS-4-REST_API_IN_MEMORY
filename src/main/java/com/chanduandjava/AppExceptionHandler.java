package com.chanduandjava;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptionHandler {
	
//	this type method of no create 
//	@ExceptionHandler
//	public ErrorResponce handleException(Exception e)
//	{
//		ErrorResponce responce=new ErrorResponce();
//		responce.setMsg(e.getMessage());
//		
//		responce.setDateTime(LocalDateTime.now());
//		
//		
//		return responce;
//	}
	
	
//	this java Developer
	@ExceptionHandler
	public ResponseEntity<ErrorResponce> handleException(Exception e)
	{
		ErrorResponce responce=new ErrorResponce();
		responce.setMsg(e.getMessage());
		
		responce.setDateTime(LocalDateTime.now());
		
		
		return new ResponseEntity<ErrorResponce>(responce,HttpStatus.BAD_GATEWAY);
	}

}
