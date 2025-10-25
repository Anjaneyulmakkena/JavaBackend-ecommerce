package com.amazon.backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="order_items")
public class OrderItem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int orderItemId;
	
	private int orderId;
	
	private int productId;
	
	private int quantity;
	
	private Double price;
	
	private LocalDateTime createdOn=LocalDateTime.now();

	private LocalDateTime updatedOn=LocalDateTime.now();
	
	public int getOrderItemId() {
	    return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
	    this.orderItemId = orderItemId;
	}

	public int getOrderId() {
	    return orderId;
	}

	public void setOrderId(int orderId) {
	    this.orderId = orderId;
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

	public void setPrice(Double price) {
	    this.price = price;
	}
	public Double getPrice() {
	    return price;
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
