package com.example.E_Comm.services;

import com.example.E_Comm.model.CartItem;
import com.example.E_Comm.model.Order;
import com.example.E_Comm.repository.CartRepository;
import com.example.E_Comm.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CartRepository cartRepository;


    public Order createOrder(String userId) {
        List<CartItem> cartItems = cartRepository.findByUserId(userId);

        double totalAmount = cartItems.stream()
                .mapToDouble(item -> item.getQuantity() * 100)
                .sum();

        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus("CREATED");
        order.setCreatedAt(Instant.now());

        Order savedOrder = orderRepository.save(order);

        cartRepository.deleteByUserId(userId);

        return savedOrder;
    }

    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId).orElse(null);
    }
}
