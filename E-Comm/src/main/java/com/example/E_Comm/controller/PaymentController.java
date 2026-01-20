package com.example.E_Comm.controller;

import com.example.E_Comm.dto.PaymentRequest;
import com.example.E_Comm.model.Payment;
import com.example.E_Comm.services.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create")
    public Payment createPayment(@RequestBody PaymentRequest request) throws Exception {
        return paymentService.createPayment(request.getOrderId(), request.getAmount());
    }
}
