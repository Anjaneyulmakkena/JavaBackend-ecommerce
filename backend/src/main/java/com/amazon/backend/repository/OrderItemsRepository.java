package com.amazon.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amazon.backend.entity.OrderItem;

public interface OrderItemsRepository extends JpaRepository<OrderItem, Integer> {
	

}
