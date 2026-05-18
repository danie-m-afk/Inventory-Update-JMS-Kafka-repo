package com.example.jms_kafka_serviceB.controller;
import com.example.jms_kafka_serviceB.entity.Inventory;
import com.example.jms_kafka_serviceB.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryRepository repository;

    @GetMapping("/all")
    public List<Inventory> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Inventory getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }
}
