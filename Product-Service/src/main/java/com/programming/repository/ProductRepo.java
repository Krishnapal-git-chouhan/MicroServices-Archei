package com.programming.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.programming.model.Product;

@Repository
public interface ProductRepo extends MongoRepository<Product, String> {

}
