package com.example.OrderService.Entity;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderRequest {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Coffee ID is required")
    @Positive(message = "Coffee ID must be a positive number")
    private Long coffeeId;
}
