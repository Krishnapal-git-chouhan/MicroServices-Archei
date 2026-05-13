package com.programming.dto;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;

import com.programming.model.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ProductResponse {

	@Id
	private String id;
	private String name;
	private String description;
	private BigDecimal price;

	
}
