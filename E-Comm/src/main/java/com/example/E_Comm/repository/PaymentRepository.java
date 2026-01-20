package com.example.E_Comm.repository;

import com.example.E_Comm.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;



public interface PaymentRepository extends MongoRepository<Payment, String> {

}
