package com.amazon.backend.pojo;

import com.amazon.backend.constant.AuthConstants;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LoginData {

	@NotNull(message =AuthConstants.ERROR_EMAIL_REQUIRED)
	@Pattern(regexp="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message="mail is invalid")

	private String email;
	
	@NotNull(message = AuthConstants.ERROR_PASSWORD_REQUIRED)
	@Size(min=8,message = AuthConstants.ERROR_PASSWORD_MIN_8_CHARS)
	private String password;
	
	public String getEmail() {
	    return email;
	}

	public void setEmail(String email) {
	    this.email = email;
	}

	public String getPassword() {
	    return password;
	}

	public void setPassword(String password) {
	    this.password = password;
	}

}
