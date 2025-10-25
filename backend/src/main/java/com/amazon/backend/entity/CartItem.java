package com.amazon.backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="cart_items")
public class CartItem {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int cartItemId;
	
	private int cartId;
	
	private int productId;
	
	private int quantity;
	
	private LocalDateTime createdOn=LocalDateTime.now();

	private LocalDateTime updatedOn=LocalDateTime.now();
	
	public int getCartItemId() {
	    return cartItemId;
	}

	public void setCartItemId(int cartItemId) {
	    this.cartItemId = cartItemId;
	}

	public int getCartId() {
	    return cartId;
	}

	public void setCartId(int cartId) {
	    this.cartId = cartId;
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
	public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(LocalDateTime updatedOn) {
        this.updatedOn = updatedOn;
    }
	
	
	

}
