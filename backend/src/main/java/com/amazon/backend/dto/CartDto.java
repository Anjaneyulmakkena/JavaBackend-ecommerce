package com.amazon.backend.dto;

public class CartDto {
	private int cartItemId;
	private int productId;
	private String title;
	private int quantity;
	private String description;
	private double price;
	private String image;
	
	
	public int getCartItemId() {
	    return cartItemId;
	}

	public void setCartItemId(int cartItemId) {
	    this.cartItemId = cartItemId;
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

	public String getDescription() {
	    return description;
	}

	public void setDescription(String description) {
	    this.description = description;
	}

	public double getPrice() {
	    return price;
	}

	public void setPrice(double price) {
	    this.price = price;
	}

	public String getImage() {
	    return image;
	}

	public void setImage(String image) {
	    this.image = image;
	}
	public String getTitle() {
	    return title;
	}

	public void setTitle(String title) {
	    this.title = title;
	}


}
