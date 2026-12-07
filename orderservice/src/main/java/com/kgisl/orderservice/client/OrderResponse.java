package com.kgisl.orderservice.client;

public record OrderResponse(String orderId, Product product, String status) {
}