package com.aijay.shoppingcartservice.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.reactive.function.client.WebClient;

import com.aijay.shoppingcartservice.dto.ApiResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductClient {

    private final WebClient webClient;
    private final CircuitBreaker circuitBreaker;

    public ApiResponse getProduct(Long id) {
        return circuitBreaker.executeSupplier(() ->
                webClient.get()
                    .uri("http://localhost:8084/api/v1/productservice/" + id)
                    .retrieve()
                    .bodyToMono(ProductResponse.class)
                    .block()
        );
    }
}