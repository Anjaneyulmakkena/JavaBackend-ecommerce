package com.amazon.backend.pojo;

import com.amazon.backend.constant.AuthConstants;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ForgotPasswordSendOtp {
	@NotNull(message =AuthConstants.ERROR_EMAIL_REQUIRED)
	@Pattern(regexp="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message="mail is invalid")

	private String email;
	public String getEmail() {
	    return email;
	}

	public void setEmail(String email) {
	    this.email = email;
	}

}
