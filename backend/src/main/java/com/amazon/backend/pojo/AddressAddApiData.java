package com.amazon.backend.pojo;

import java.time.LocalDateTime;

import com.amazon.backend.enums.AddressType;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AddressAddApiData {
	
	    
	

	

	    @JsonProperty("user_id")
	    private int userId;

	    @JsonProperty("address_line1")
	    private String addressLine1;

	    @JsonProperty("address_line2")
	    private String addressLine2;

	    private String city;
	    private String state;

	    @JsonProperty("pin_code")
	    private String pinCode;

	    private String country;
	    private Double latitude;
	    private Double longitude;

	    @JsonProperty("is_default")
	    private Boolean isDefault;

	    @JsonProperty("address_type")
	    private AddressType addressType;

	    // ---------- Getters & Setters ----------
	    
	    public int getUserId() {
	        return userId;
	    }

	    public void setUserId(int userId) {
	        this.userId = userId;
	    }

	    public String getAddressLine1() {
	        return addressLine1;
	    }

	    public void setAddressLine1(String addressLine1) {
	        this.addressLine1 = addressLine1;
	    }

	    public String getAddressLine2() {
	        return addressLine2;
	    }

	    public void setAddressLine2(String addressLine2) {
	        this.addressLine2 = addressLine2;
	    }

	    public String getCity() {
	        return city;
	    }

	    public void setCity(String city) {
	        this.city = city;
	    }

	    public String getState() {
	        return state;
	    }

	    public void setState(String state) {
	        this.state = state;
	    }

	    public String getPinCode() {
	        return pinCode;
	    }

	    public void setPinCode(String pinCode) {
	        this.pinCode = pinCode;
	    }

	    public String getCountry() {
	        return country;
	    }

	    public void setCountry(String country) {
	        this.country = country;
	    }

	    public Double getLatitude() {
	        return latitude;
	    }

	    public void setLatitude(Double latitude) {
	        this.latitude = latitude;
	    }

	    public Double getLongitude() {
	        return longitude;
	    }

	    public void setLongitude(Double longitude) {
	        this.longitude = longitude;
	    }

	    public Boolean getIsDefault() {
	        return isDefault;
	    }

	    public void setIsDefault(Boolean isDefault) {
	        this.isDefault = isDefault;
	    }

	    public AddressType getAddressType() {
	        return addressType;
	    }

	    public void setAddressType(AddressType addressType) {
	        this.addressType = addressType;
	    }
	}

	    
	



