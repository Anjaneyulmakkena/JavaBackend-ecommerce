package com.amazon.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.backend.entity.Product;
import com.amazon.backend.payload.ApiResponse;
import com.amazon.backend.pojo.SearchProductsApiData;
import com.amazon.backend.service.ProductsService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductsService productsService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<Product>>> searchProducts(@RequestBody SearchProductsApiData searchProductsApiData) {
        List<Product> products = productsService.searchProduct(searchProductsApiData);

        ApiResponse<List<Product>> apiResponse = new ApiResponse<>(
                true,
                "Products fetched successfully",
                products
        );

        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
    
    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<Product>> getMethodName(@PathVariable int productId) {
    	Product product=productsService.getProductData(productId);
    	ApiResponse<Product> apiResponse = new ApiResponse<Product>(
                true,
                "ok",
                product
        );
    	return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
}
