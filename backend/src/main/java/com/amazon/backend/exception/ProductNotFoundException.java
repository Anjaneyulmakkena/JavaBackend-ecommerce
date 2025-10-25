package com.amazon.backend.exception;

import org.hibernate.internal.util.StringHelper;

public class ProductNotFoundException extends RuntimeException{
	public ProductNotFoundException(String message) {
		super(message);
	}

}
