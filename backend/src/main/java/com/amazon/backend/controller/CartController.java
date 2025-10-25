package com.amazon.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.backend.dto.CartDto;
import com.amazon.backend.entity.Product;
import com.amazon.backend.payload.ApiResponse;
import com.amazon.backend.pojo.AddToCartData;
import com.amazon.backend.pojo.UpdateCartData;
import com.amazon.backend.service.CartService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cart")
public class CartController {
	
	@Autowired
	private CartService cartService;
	
	@PostMapping("/add")
	public ResponseEntity<ApiResponse<String>> addToCart(@Valid @RequestBody AddToCartData addToCartData){
		
		cartService.addToCart(addToCartData);

        ApiResponse<String> apiResponse = new ApiResponse<String>(
                true,
                "ok",
                "Added to cart succesfully"
        );

		return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
		
	}
	
	@GetMapping("/view/{userId}")
	public ResponseEntity< ApiResponse<List<CartDto>>> getCart(@PathVariable int userId) {
		//Here first we need to find cart id based on user id
		//Then we need to find cart items based on above cart id
		//Then we will get all the cart items
		List<CartDto> dataList = cartService.getCart(userId);

        ApiResponse<List<CartDto>> apiResponse = new ApiResponse<List<CartDto>>(
                true,
                "ok",
                dataList
        );

		return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
	}
    
	
	@PutMapping("/update/{cartItemId}")
	public ResponseEntity<ApiResponse<String>> updateCart(@PathVariable int cartItemId,@RequestBody UpdateCartData updateCartData){
		cartService.updateCart(cartItemId, updateCartData);
		 ApiResponse<String> apiResponse = new ApiResponse<String>(
	                true,
	                "ok",
	                "Successfully added to cart items"
	        );
		return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
	}

	
	
	@DeleteMapping("/delete/{cartItemId}")
	public ResponseEntity<ApiResponse<String>> deleteCartItem(@PathVariable int cartItemId){
		 cartService.deleteCartItem(cartItemId);
		 ApiResponse<String> apiResponse = new ApiResponse<String>(
	                true,
	                "ok",
	                "Product successfully deleted"
	        );
		return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
	}
}
