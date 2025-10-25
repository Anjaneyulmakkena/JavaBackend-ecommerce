package com.amazon.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.amazon.backend.entity.Product;
import com.amazon.backend.exception.ProductNotFoundException;
import com.amazon.backend.pojo.SearchProductsApiData;
import com.amazon.backend.repository.ProductsRepository;

@Service
public class ProductsService {
	
	@Autowired
	private ProductsRepository productsRepository;
	
	@Transactional
	public List<Product> searchProduct(SearchProductsApiData searchProductsApiData){
		
		List<Product> products=productsRepository.searchProducts(searchProductsApiData.getSearchWord());
		return products;
		
	}
	
	public Product getProductData(int productId) {
		Optional<Product> dbDataOptional=productsRepository.findById(productId);
		if(dbDataOptional.isEmpty() == true) {
			throw new ProductNotFoundException("Product not found");
		}
		return dbDataOptional.get();
	}

}
