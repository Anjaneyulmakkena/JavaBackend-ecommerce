package com.amazon.backend.pojo;

import com.amazon.backend.constant.AuthConstants;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupData {
	@NotNull(message = AuthConstants.ERROR_FIRST_NAME_REQUIRED)
	@Size(min=3,message = AuthConstants.ERROR_FIRST_MIN_3_CHARS)
	private String firstname;
	
	@NotNull(message = AuthConstants.ERROR_LAST_NAME_REQUIRED)
	@Size(min=3,message = AuthConstants.ERROR_LAST_MIN_3_CHARS)
	private String lastname;
	
	@NotNull(message =AuthConstants.ERROR_EMAIL_REQUIRED)
	@Pattern(regexp="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message="mail is invalid")

	private String email;
	
	@NotNull(message = AuthConstants.ERROR_PASSWORD_REQUIRED)
	@Size(min=8,message = AuthConstants.ERROR_PASSWORD_MIN_8_CHARS)
	private String password;
	
	@Size(min=10,message = AuthConstants.ERROR_MOBILE_MIN_10_CHARS)
	@NotNull(message = AuthConstants.ERROR_MOBILE_REQUIRED)
	private String phonenumber;
	
	public String getFirstname() {
	    return firstname;
	}

	public void setFirstname(String firstname) {
	    this.firstname = firstname;
	}

	public String getLastname() {
	    return lastname;
	}

	public void setLastname(String lastname) {
	    this.lastname = lastname;
	}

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

	public String getPhonenumber() {
	    return phonenumber;
	}

	public void setPhonenumber(String phonenumber) {
	    this.phonenumber = phonenumber;
	}
	


}
