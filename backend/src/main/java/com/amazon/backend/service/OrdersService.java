package com.amazon.backend.service;







import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazon.backend.entity.Cart;
import com.amazon.backend.entity.CartItem;
import com.amazon.backend.entity.Order;
import com.amazon.backend.entity.OrderItem;
import com.amazon.backend.entity.Product;
import com.amazon.backend.enums.OrderStatus;
import com.amazon.backend.exception.CartIdNotValidException;
import com.amazon.backend.pojo.OrderCreateApiData;
import com.amazon.backend.repository.CartItemRepository;
import com.amazon.backend.repository.CartRepository;
import com.amazon.backend.repository.OrderItemsRepository;
import com.amazon.backend.repository.OrderRepository;
import com.amazon.backend.repository.ProductsRepository;

import jakarta.validation.spi.ValidationProvider;

@Service
public class OrdersService {
	
	@Autowired
	private CartItemRepository cartItemRepository;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private ProductsRepository productsRepository;
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private OrderItemsRepository orderItemsRepository;
	
	
		 public Order createOrder(OrderCreateApiData apiData) {
			Optional<Cart> cartOptional=cartRepository.findByCartIdAndUserId(apiData.getCartId(),apiData.getUserId());
			if(cartOptional.isEmpty()) {
				throw new CartIdNotValidException("Cart not found with that id", apiData.getCartId(), apiData.getUserId());
			}
			Cart cart = cartOptional.get();
			List<CartItem> cartItems = cartItemRepository.findByCartId(apiData.getCartId());
			Double totalPrice=0.0;
			
			for(CartItem cartItem:cartItems) {
				Optional<Product> optionalProduct=productsRepository.findById(cartItem.getProductId());
				Product product=optionalProduct.get();
				totalPrice=totalPrice+(product.getPrice()*cartItem.getQuantity());
			}
			Order order=new Order();
			order.setUserId(apiData.getUserId());
			order.setTotalAmount(totalPrice);
			order.setBillingAddressId(apiData.getAddressId());
			order.setShippingAddressId(apiData.getAddressId());
			order.setOrderStatus(OrderStatus.Pending);
			order=orderRepository.save(order);
			for(CartItem cartItem:cartItems) {
				OrderItem orderItem = new OrderItem();
				orderItem.setOrderId(order.getOrderId());
				orderItem.setProductId(cartItem.getProductId());
				Optional<Product> optionalProduct=productsRepository.findById(cartItem.getProductId());
				Product product=optionalProduct.get();
				orderItem.setPrice(product.getPrice());
				orderItem.setQuantity(cartItem.getQuantity());
				
				orderItemsRepository.save(orderItem);
			}
			return order;
		}
		
	}


