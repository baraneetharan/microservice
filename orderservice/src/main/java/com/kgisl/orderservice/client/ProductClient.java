package com.kgisl.orderservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Component
public class ProductClient {

    private final RestClient restClient;

    // public ProductClient(@Value("${product.service.url}") String productServiceUrl) {
    //     this.restClient = RestClient.builder()
    //             .baseUrl(productServiceUrl)
    //             .build();
    // }

    public ProductClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://productservice")
                .build();
    }
    

    @CircuitBreaker(name = "productService", fallbackMethod = "getAllProductsFallback")
    public String getAllProducts() {
        return restClient.get()
                .uri("/products")
                .retrieve()
                .body(String.class);
    }

    public String getAllProductsFallback(Throwable throwable) {
        return "Product service is temporarily unavailable. "
                + "Please try again later.";
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "productFallback")
    public String getProduct(Long productId) {
        return restClient.get()
                .uri("/products/{id}", productId)
                .retrieve()
                .body(String.class);
    }

    public String productFallback(Long productId, Throwable throwable) {
        return "Product service is temporarily unavailable. "
                + "Please try again later.";
    }
}