package com.amazon.backend.service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.amazon.backend.entity.User;
import com.amazon.backend.enums.UserRole;
import com.amazon.backend.exception.InvalidPasswordException;
import com.amazon.backend.exception.UserAlreadyExistsException;
import com.amazon.backend.exception.UserNotFoundException;
import com.amazon.backend.pojo.ForgotPasswordSendOtp;
import com.amazon.backend.pojo.LoginData;
import com.amazon.backend.pojo.SignupData;
import com.amazon.backend.repository.UserRepository;
import com.amazon.backend.utils.AuthUtility;

@Service
public class AuthService {
	
	public PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtService jwtService;
	
	
	public Map<String, Object> signup(SignupData signupData) {
		Optional<User> dbOptional =userRepository.findByEmail(signupData.getEmail());
		if(dbOptional.isPresent()) {
			throw new UserAlreadyExistsException("User Already exists please Login");
		}
		
		User user = new User();
		user.setFirstName(signupData.getFirstname());
		user.setLastName(signupData.getLastname());
		user.setEmail(signupData.getEmail());
		user.setPasswordHash(passwordEncoder.encode(signupData.getPassword()));
		user.setPhoneNumber(signupData.getPhonenumber());
		user.setRole(UserRole.BUYER);
		 
		 String token=jwtService.generateJwtToken(user);
		 Map<String, Object> responseMap=new HashMap<String, Object>();
		 responseMap.put("userData",user);
		 responseMap.put("token",token);
		 return responseMap;
}
	public Map<String, Object> login(LoginData loginData){
		Optional<User> dbUserOptional =userRepository.findByEmail(loginData.getEmail());
		if(dbUserOptional.isEmpty()) {
			throw new UserNotFoundException("User not found please Sign up");
		}
		User user=dbUserOptional.get();
		if(passwordEncoder.matches(loginData.getPassword(),user.getPasswordHash())==false) {
			throw new InvalidPasswordException("Password is not correct please enter correct password");
		}
		String token= jwtService.generateJwtToken(user);
		Map<String, Object> responseMap=new HashMap<String, Object>();
		responseMap.put("userData",user);
		responseMap.put("token",token);
		return responseMap;
	}
  
	
	public String forgotPasswordSendOtp(ForgotPasswordSendOtp forgotPasswordSendOtp) {
		Optional<User> dbUserOptional =userRepository.findByEmail(forgotPasswordSendOtp.getEmail());
		if(dbUserOptional.isEmpty()) {
			throw new UserNotFoundException("User not found");
		}
		int otp=AuthUtility.generateOtp();
	
		//Use aws smtp email services for otp sending to email.
		//Add dependencies also.
		return "OTP send to your mail please check your mail";
		
	}
}
