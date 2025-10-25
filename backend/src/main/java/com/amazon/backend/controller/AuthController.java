package com.amazon.backend.controller;


import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.backend.entity.User;
import com.amazon.backend.payload.ApiResponse;
import com.amazon.backend.pojo.ForgotPasswordSendOtp;
import com.amazon.backend.pojo.LoginData;
import com.amazon.backend.pojo.SignupData;
import com.amazon.backend.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/signup")
	public ResponseEntity<ApiResponse<User>> signup(@Valid @RequestBody SignupData signupData) {
	    Map<String, Object> data = authService.signup(signupData);

	    ApiResponse<User> apiResponse = new ApiResponse<User>(
	            true,
	            "Account created successfully",
	            (User) data.get("userData")
	    );

	    HttpHeaders headers = new HttpHeaders();
	    headers.add("Authorization", "Bearer " + data.get("token"));

	    return ResponseEntity
	            .status(HttpStatus.OK)
	            .headers(headers)
	            .body(apiResponse);
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<User>> login(@Valid @RequestBody LoginData loginData)  {
		Map<String, Object> dataMap = authService.login(loginData);
		 ApiResponse<User> apiResponse = new ApiResponse<User>(
		            true,
		            "Login Successfully done",
		            (User) dataMap.get("userData")
		    );
          
		 HttpHeaders headers = new HttpHeaders();
		 headers.add("Authorization", "Bearer " + dataMap.get("token"));
		 return ResponseEntity
		            .status(HttpStatus.OK)
		            .headers(headers)
		            .body(apiResponse);
		}
	
	@PostMapping("/forgot-password/send-otp")
	public String forgotPassword(@RequestBody ForgotPasswordSendOtp forgotPasswordSendOtp) {
		String dataMap = authService.forgotPasswordSendOtp(forgotPasswordSendOtp);
		return dataMap;
	}
}



