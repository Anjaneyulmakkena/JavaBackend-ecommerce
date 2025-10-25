package com.amazon.backend.pojo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AddToCartData {
	
	@NotNull
	
	@Positive(message="UserId msut be greater than 0")
	private int userId;
	
	@NotNull

	@Positive(message="ProductId msut be greater than 0")
	private int productId;
	
	@NotNull

	@Positive(message="Quantity msut be greater than 0")
	private int quantity;
	
	
	public int getUserId() {
	    return userId;
	}

	public void setUserId(int userId) {
	    this.userId = userId;
	}

	public int getProductId() {
	    return productId;
	}

	public void setProductId(int productId) {
	    this.productId = productId;
	}

	public int getQuantity() {
	    return quantity;
	}

	public void setQuantity(int quantity) {
	    this.quantity = quantity;
	}

}
