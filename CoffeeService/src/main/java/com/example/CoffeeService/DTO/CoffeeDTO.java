package com.example.CoffeeService.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CoffeeDTO {
    @NotBlank(message = "Coffee name is required")
    private String name;

    @Positive(message = "Price must be a positive number")
    private Double price;
}
