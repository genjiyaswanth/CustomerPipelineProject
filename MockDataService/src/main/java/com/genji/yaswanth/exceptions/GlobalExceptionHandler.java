package com.genji.yaswanth.exceptions;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.genji.yaswanth.model.ErrorData;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<Map<String,Object>> handleCustomerNotFoundException(CustomerNotFoundException cnfx){
		ErrorData errorData = new ErrorData(cnfx.getMessage(), HttpStatus.NOT_FOUND.value(), new Date().toString(),"Cusomter");
		Map<String,Object> error = new HashMap<>();
		error.put("error", errorData);
		ResponseEntity<Map<String,Object>> response = new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
		return response;
	}
}
