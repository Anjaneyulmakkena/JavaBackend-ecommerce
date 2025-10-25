package com.amazon.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.backend.entity.Order;
import com.amazon.backend.payload.ApiResponse;
import com.amazon.backend.pojo.OrderCreateApiData;
import com.amazon.backend.service.OrdersService;

import jakarta.persistence.Entity;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	private OrdersService ordersService;
	
	@PostMapping("/create")
	public ResponseEntity<ApiResponse<Order>> createOrder(@RequestBody OrderCreateApiData orderCreateApiData ) {
		Order order=ordersService.createOrder(orderCreateApiData);
		ApiResponse<Order> apiResponse = new ApiResponse<Order>(
                true,
                "ok",
                order
        );
	return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
}

	}
	


