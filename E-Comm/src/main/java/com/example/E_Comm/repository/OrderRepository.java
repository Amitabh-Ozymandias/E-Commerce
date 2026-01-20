package com.example.E_Comm.repository;

import com.example.E_Comm.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;



public interface OrderRepository extends MongoRepository<Order, String> {

}
