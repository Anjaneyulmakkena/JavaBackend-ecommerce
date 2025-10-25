package com.amazon.backend.scheduler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.amazon.backend.repository.CartRepository;


@Service
public class CartSchedule {
	
	@Autowired
	private CartRepository cartRepository;
	
	
	@Transactional
	@Scheduled(cron="0 * * * * ?")
	public void sendCartRemainders() {
		System.out.println("Running cart remainders from schedulers");
		List<Object[]> cartData=cartRepository.getCartRemainders();
		for(Object[] row:cartData) {
			System.out.println(row[1]);
		}
	}
	

}
