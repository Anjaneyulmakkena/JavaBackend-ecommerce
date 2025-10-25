package com.amazon.backend.payload;

public class ApiResponse<T> {
	private boolean success;
	private String messageString;
	private T data;
	
	 public ApiResponse() {
	    }

	    // 🟢 All-args constructor
	    public ApiResponse(boolean success, String messageString, T data) {
	        this.success = success;
	        this.messageString = messageString;
	        this.data = data;
	    }

	    // 🟢 Getters and Setters
	    public boolean isSuccess() {
	        return success;
	    }

	    public void setSuccess(boolean success) {
	        this.success = success;
	    }

	    public String getMessageString() {
	        return messageString;
	    }

	    public void setMessageString(String messageString) {
	        this.messageString = messageString;
	    }

	    public T getData() {
	        return data;
	    }

	    public void setData(T data) {
	        this.data = data;
	    }

}
