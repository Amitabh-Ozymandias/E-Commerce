package com.example.E_Comm.services;

import com.example.E_Comm.client.PaymentServiceClient;
import com.example.E_Comm.model.Order;
import com.example.E_Comm.model.Payment;
import com.example.E_Comm.repository.OrderRepository;
import com.example.E_Comm.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final PaymentServiceClient paymentServiceClient;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderRepository orderRepository,
                          PaymentServiceClient paymentServiceClient) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.paymentServiceClient = paymentServiceClient;
    }

    public Payment createPayment(String orderId, double amount) throws Exception {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        String razorpayOrderId = paymentServiceClient.createRazorpayOrder(amount, orderId);

        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setStatus("PENDING");
        payment.setPaymentId(razorpayOrderId);
        payment.setCreatedAt(Instant.now());

        return paymentRepository.save(payment);
    }

    public void updatePaymentStatus(String razorpayPaymentId, String status) {

        Payment payment = paymentRepository.findAll()
                .stream()
                .filter(p -> p.getPaymentId().equals(razorpayPaymentId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if ("captured".equals(status)) {
            payment.setStatus("SUCCESS");
        } else {
            payment.setStatus("FAILED");
        }

        paymentRepository.save(payment);

        Order order = orderRepository.findById(payment.getOrderId()).orElseThrow();
        order.setStatus(payment.getStatus().equals("SUCCESS") ? "PAID" : "FAILED");
        orderRepository.save(order);
    }
}
