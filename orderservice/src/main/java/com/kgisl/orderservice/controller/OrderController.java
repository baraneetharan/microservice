package com.kgisl.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kgisl.orderservice.client.ProductClient;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final ProductClient productClient;

    public OrderController(ProductClient productClient) {
        this.productClient = productClient;
    }

    @GetMapping
    public String getAllOrders() {
        return productClient.getAllProducts();
    }

    @GetMapping("/{orderId}")
    public String getOrder(@PathVariable Long orderId) {
        String product = productClient.getProduct(1L);

        return "Order ID: " + orderId
                + ", Product details: " + product;
    }
}