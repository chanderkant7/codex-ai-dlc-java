package com.example.itemsapi.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateItemRequest(
        @NotBlank(message = "name is required")
        @Size(max = 80, message = "name must be at most 80 characters")
        String name,

        @Size(max = 240, message = "description must be at most 240 characters")
        String description,

        @DecimalMin(value = "0.01", message = "price must be greater than 0")
        double price
) {
}
