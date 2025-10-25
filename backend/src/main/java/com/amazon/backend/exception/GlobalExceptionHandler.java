package com.amazon.backend.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.amazon.backend.payload.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationErrors(MethodArgumentNotValidException ex) {
		Map<String,String> errorsMap=new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors().forEach(error->{
			errorsMap.put(error.getField(),error.getDefaultMessage());
		});
		ApiResponse<Map<String,String>> response= new ApiResponse<>(false,"API Failed",errorsMap);
		
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<String>> handleException(Exception ex){
		ApiResponse<String> response = new ApiResponse<String>(false,"failed",ex.getMessage());
		return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiResponse<String>> handleUserNotFoundException(UserNotFoundException ex){
		ApiResponse<String> response = new ApiResponse<String>(false,"failed",ex.getMessage());
		return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidPasswordException.class)
	public ResponseEntity<ApiResponse<String>> handleUserNotFoundException(InvalidPasswordException ex){
		ApiResponse<String> response = new ApiResponse<String>(false,"failed",ex.getMessage());
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(EmptyCartException.class)
	public ResponseEntity<ApiResponse<String>> handleEmptyCartException(EmptyCartException ex){
		ApiResponse<String> response = new ApiResponse<String>(false,"failed",ex.getMessage());
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	


	@ExceptionHandler(AddressNotFoundException.class)
	public ResponseEntity<ApiResponse<String>> handleAddressNotFoundException(AddressNotFoundException ex){
		ApiResponse<String> response = new ApiResponse<String>(false,"failed",ex.getMessage());
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(CartIdNotValidException.class)
	public ResponseEntity<ApiResponse<String>> handleCartIdNotFoundException(CartIdNotValidException ex){
		ApiResponse<String> response = new ApiResponse<String>(false,"failed",ex.getMessage());
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	

}