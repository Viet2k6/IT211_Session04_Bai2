package com.example.it211_session04_bai2.controller;

import com.example.it211_session04_bai2.model.Order;
import com.example.it211_session04_bai2.model.OrderRequest;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        
        return new Order(
                orderId,
                request.customerName(),
                request.address(),
                request.productId(),
                request.quantity()
        );
    }
}
