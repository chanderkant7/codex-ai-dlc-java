package com.example.itemsapi.service;

import com.example.itemsapi.model.CreateItemRequest;
import com.example.itemsapi.model.Item;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private final List<Item> items = new ArrayList<>();
    private final Clock clock;

    public ItemService() {
        this(Clock.systemUTC());
    }

    ItemService(Clock clock) {
        this.clock = clock;
        items.add(new Item(UUID.fromString("11111111-1111-1111-1111-111111111111"),
                "Notebook", "Hardcover planning notebook", 8.99, Instant.now(clock)));
        items.add(new Item(UUID.fromString("22222222-2222-2222-2222-222222222222"),
                "Marker", "Fine-tip black marker", 2.49, Instant.now(clock)));
    }

    public synchronized List<Item> findAll() {
        return List.copyOf(items);
    }

    public synchronized Item create(CreateItemRequest request) {
        Item item = new Item(
                UUID.randomUUID(),
                request.name().trim(),
                normalize(request.description()),
                request.price(),
                Instant.now(clock)
        );
        items.add(item);
        return item;
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }
        return value.trim();
    }
}
