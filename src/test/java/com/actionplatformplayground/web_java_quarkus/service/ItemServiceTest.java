package com.actionplatformplayground.web_java_quarkus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.actionplatformplayground.web_java_quarkus.core.NotFoundException;
import com.actionplatformplayground.web_java_quarkus.core.ValidationException;
import com.actionplatformplayground.web_java_quarkus.dto.Item;
import com.actionplatformplayground.web_java_quarkus.repository.ItemRepository;
import org.junit.jupiter.api.Test;

class ItemServiceTest {
    private final ItemService service = new ItemService(new ItemRepository());

    @Test
    void createsAndGetsWithoutHttp() {
        Item item = service.create(" pen ");
        assertEquals("pen", item.name());
        assertEquals(item, service.get(item.id()));
        assertEquals(1, service.list().size());
    }

    @Test
    void refusesBadNamesAndUnknownIds() {
        assertThrows(ValidationException.class, () -> service.create(""));
        assertThrows(ValidationException.class, () -> service.create("x".repeat(41)));
        assertThrows(NotFoundException.class, () -> service.get(1));
    }
}
