package com.example.itemsapi.model;

import java.time.Instant;
import java.util.UUID;

public record Item(
        UUID id,
        String name,
        String description,
        double price,
        Instant createdAt
) {
}
