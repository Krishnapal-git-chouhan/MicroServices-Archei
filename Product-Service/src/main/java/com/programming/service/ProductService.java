package com.programming.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.programming.dto.ProductRequest;
import com.programming.dto.ProductResponse;
import com.programming.model.Product;
import com.programming.repository.ProductRepo;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
	
	private final ProductRepo productRepo;
	
	
	public void create(ProductRequest productRequest) {
		Product product = Product.builder()
				.name(productRequest.getName())
				.description(productRequest.getDescription())
				.price(productRequest.getPrice())
				.build();
		
		productRepo.save(product);
		log.info("product {} saved successfuly", product.getId());
		
	}
	
	public List<ProductResponse> getAllProduct(){
		
		List<Product> products = productRepo.findAll();
		
		return products.stream().map(this :: mapToProduct).toList();
	}
	
	private ProductResponse mapToProduct(Product product) {
		
		return ProductResponse.builder()
				.id(product.getId())
				.name(product.getName())
				.description(product.getDescription())
				.price(product.getPrice())
				.build();
	}

}
