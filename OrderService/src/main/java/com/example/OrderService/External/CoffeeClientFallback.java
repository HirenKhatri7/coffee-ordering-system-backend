package com.example.OrderService.External;

import org.springframework.stereotype.Component;

@Component
public class CoffeeClientFallback implements CoffeeClient {

    @Override
    public CoffeeDTO getCoffeeById(Long id) {
        throw new RuntimeException("Coffee Service is currently unavailable. Please try again later.");
    }
}
