package com.example.jms_kafka_serviceB.service;

import com.example.jms_kafka_serviceB.dto.InventoryDto;
import com.example.jms_kafka_serviceB.entity.Inventory;
import com.example.jms_kafka_serviceB.repository.InventoryRepository;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumerService {

    @Autowired
    private InventoryRepository repository;

    private final ObjectMapper objectMapper =
            new ObjectMapper();

    @KafkaListener(
            topics = "demo1",
            groupId = "inventory-group"
    )
    public void consume(String message) {

        try {

            System.out.println("MESSAGE RECEIVED");

            System.out.println(message);

            InventoryDto dto =
                    objectMapper.readValue(
                            message,
                            InventoryDto.class
                    );

            Inventory inv = new Inventory();

            inv.setItemId(dto.getItemId());
            inv.setQuantity(dto.getQuantity());
            inv.setWarehouse(dto.getWarehouse());
            inv.setTimestamp(dto.getTimestamp());

            repository.save(inv);

            System.out.println("SAVED TO MONGO");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}