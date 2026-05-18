package com.example.it211_session04_bai2.model;

public record Order(
        String orderId,
        String customerName,
        String address,
        String productId,
        int quantity
) {
}
