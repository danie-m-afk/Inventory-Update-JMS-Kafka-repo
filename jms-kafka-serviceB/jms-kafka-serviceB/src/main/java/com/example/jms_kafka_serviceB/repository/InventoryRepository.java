package com.example.jms_kafka_serviceB.repository;

import com.example.jms_kafka_serviceB.entity.Inventory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface InventoryRepository extends MongoRepository<Inventory, String> {
}
