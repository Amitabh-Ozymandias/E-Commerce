package com.example.E_Comm.repository;

import com.example.E_Comm.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
