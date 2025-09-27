package com.sathya.restapi.advice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.Exception.EmployeeNotFoundException;
import com.sathya.restapi.model.APIErrorRepsonse;

import io.swagger.v3.oas.annotations.headers.Header;

@RestController

public class EmployeeControllerAdvice {
	@ExceptionHandler(EmployeeNotFoundException.class)
	
	public ResponseEntity<APIErrorRepsonse> handlenotfound(EmployeeNotFoundException ex)
	{
		
		APIErrorRepsonse apiErrorRepsonse = new APIErrorRepsonse();
				apiErrorRepsonse.setStatuscode(HttpStatus.NOT_FOUND.value());
				apiErrorRepsonse.setMessage(ex.getMessage());
				apiErrorRepsonse.setDateTime(LocalDateTime.now());
				
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.header("info", "employee not found")
						.body(apiErrorRepsonse);
		                        
	}

}
