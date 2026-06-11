package com.ecommerce.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecommerce.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionalHandler {
	
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<ApiResponse> handleUserExists(
	        UserAlreadyExistsException ex) {

	    return ResponseEntity.badRequest()
	            .body(
	                    ApiResponse.builder()
	                            .success(false)
	                            .message(ex.getMessage())
	                            .build()
	            );
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse> handleValidation(
	        MethodArgumentNotValidException ex) {

	    String error =
	            ex.getBindingResult()
	                    .getFieldError()
	                    .getDefaultMessage();

	    return ResponseEntity.badRequest()
	            .body(
	                    ApiResponse.builder()
	                            .success(false)
	                            .message(error)
	                            .build()
	            );
	}
}
