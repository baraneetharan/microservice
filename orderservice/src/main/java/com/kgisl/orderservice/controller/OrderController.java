package com.kgisl.orderservice.controller;
 
import java.util.UUID;
 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kgisl.orderservice.client.OrderResponse;
import com.kgisl.orderservice.client.Product;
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
        return "Orders Service - Products: " + productClient.getAllProducts();
    }
 
    @GetMapping("/{productId}")
    public OrderResponse getOrder(@PathVariable Long productId) {
        Product product = productClient.getProduct(productId);
        if (product == null) {
            return new OrderResponse(
                    UUID.randomUUID().toString(), null, "PRODUCT_SERVICE_UNAVAILABLE");
        }
        return new OrderResponse(UUID.randomUUID().toString(), product, "CREATED");
    }
}
 
 