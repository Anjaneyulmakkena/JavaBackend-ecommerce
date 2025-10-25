package com.amazon.backend.pojo;

public class OrderCreateApiData {
	private int userId;
	private int cartId;
	private int addressId;
	
	
	public int getUserId() {
	    return userId;
	}

	public void setUserId(int userId) {
	    this.userId = userId;
	}

	public int getCartId() {
	    return cartId;
	}

	public void setCartId(int cartId) {
	    this.cartId = cartId;
	}

	public int getAddressId() {
	    return addressId;
	}

	public void setAddressId(int addressId) {
	    this.addressId = addressId;
	}

}
