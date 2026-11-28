package com.actionplatformplayground.web_java_quarkus.service;

import com.actionplatformplayground.web_java_quarkus.core.NotFoundException;
import com.actionplatformplayground.web_java_quarkus.core.ValidationException;
import com.actionplatformplayground.web_java_quarkus.dto.Item;
import com.actionplatformplayground.web_java_quarkus.repository.ItemRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

/** Business rules for items. Receives the repository; never touches HTTP. */
@ApplicationScoped
public class ItemService {
    static final int MAX_NAME = 40;

    private final ItemRepository repository;

    @Inject
    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public List<Item> list() {
        return repository.list();
    }

    public Item get(int id) {
        return repository.get(id).orElseThrow(() -> new NotFoundException("item " + id + " not found"));
    }

    public Item create(String rawName) {
        String name = rawName == null ? "" : rawName.trim();
        if (name.isEmpty()) {
            throw new ValidationException("name is required", "name");
        }
        if (name.length() > MAX_NAME) {
            throw new ValidationException("name is longer than " + MAX_NAME + " characters", "name");
        }
        return repository.add(name);
    }
}
