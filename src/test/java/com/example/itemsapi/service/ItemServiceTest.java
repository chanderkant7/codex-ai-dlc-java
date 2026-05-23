package com.example.itemsapi.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.itemsapi.model.CreateItemRequest;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.api.Test;

class ItemServiceTest {

    @Test
    void createTrimsInputAndStoresItem() {
        Clock clock = Clock.fixed(Instant.parse("2026-05-20T00:00:00Z"), ZoneOffset.UTC);
        ItemService service = new ItemService(clock);

        var item = service.create(new CreateItemRequest("  Pencil  ", "  HB graphite  ", 1.25));

        assertThat(item.name()).isEqualTo("Pencil");
        assertThat(item.description()).isEqualTo("HB graphite");
        assertThat(item.createdAt()).isEqualTo(Instant.parse("2026-05-20T00:00:00Z"));
        assertThat(service.findAll()).hasSize(3);
    }
}
