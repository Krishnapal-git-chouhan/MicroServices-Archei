package com.programming;


import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester.MockMvcRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.github.dockerjava.zerodep.shaded.org.apache.hc.core5.http.ContentType;

import com.programming.dto.ProductRequest;
import com.programming.repository.ProductRepo;
import com.programming.service.ProductService;

import lombok.Builder;
import lombok.extern.slf4j.Slf4j;

//@Builder
@SpringBootTest
@Testcontainers
@AutoConfigureMockMvc
@Slf4j
class ProductServiceApplicationTests {
	
	@Container
	static MongoDBContainer mongoDBContainers = new MongoDBContainer("mongo:4.2.2");
	
	@Autowired
	private MockMvc mockMvc;
	
//	@Autowired
	private final ObjectMapper mapper = new ObjectMapper();
	
	@Autowired
	private ProductRepo productRepo;
	
	@DynamicPropertySource
	static void setProperties(DynamicPropertyRegistry dym) {
		dym.add("spring.data.mongodb.uri", mongoDBContainers :: getReplicaSetUrl);
	}

//	@Test
	void contextLoads() {
	}
	
//	@Test
	void shouldCreateProduct() throws Exception{
		ProductRequest productRequest = getProductRequest();

		String productRequestString = mapper.writeValueAsString(productRequest);
		mockMvc.perform(MockMvcRequestBuilders.post("/api/product")
				.contentType(MediaType.	APPLICATION_JSON)
				.content(productRequestString))
				.andExpect(status().isCreated());
		Assertions.assertEquals(1, productRepo.findAll().size());
	}

//	private ProductRequest getProductRequest() {
//		return ProductRequest.builder()
//				.name("iphone 13")
//				.description("iphone")
//				.price(BigDecimal.valueOf(1200))
//				.build();
//
//	}

	private ProductRequest getProductRequest() {
		ProductRequest request = new ProductRequest();
		request.setName("iphone 13");
		request.setDescription("iphone");
		request.setPrice(BigDecimal.valueOf(1200));
		return request;
	}
}
