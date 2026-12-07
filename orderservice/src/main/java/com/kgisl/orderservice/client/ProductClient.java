package com.kgisl.orderservice.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ProductClient {

    private static final Logger log =
            LoggerFactory.getLogger(ProductClient.class);

    private final RestClient client;

    public ProductClient() {
        this.client = RestClient.builder()
                .baseUrl("https://product-service-1kia.onrender.com")
                .build();
    }

    @CircuitBreaker(name = "product", fallbackMethod = "getAllProductsFallback")
    public String getAllProducts() {
        return client.get()
                .uri("/products")
                .retrieve()
                .body(String.class);
    }

    @CircuitBreaker(name = "product", fallbackMethod = "getProductFallback")
    public Product getProduct(Long productId) {
        try {
            return client.get()
                    .uri("/products/{id}", productId)
                    .retrieve()
                    .body(Product.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found");
        }
    }

    public String getAllProductsFallback(Throwable throwable) {
        log.error("Product Service request failed", throwable);
        return "Orders Service - Product service is currently unavailable. Please try again later.";
    }

    public Product getProductFallback(
            Long productId, Throwable throwable) {
        log.error("Failed to fetch product ID: {}", productId, throwable);
        return null;
    }
}