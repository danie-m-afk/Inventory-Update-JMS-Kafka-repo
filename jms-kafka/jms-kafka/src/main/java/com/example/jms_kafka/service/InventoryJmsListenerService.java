package com.example.jms_kafka.service;

import com.example.jms_kafka.dto.InventoryDto;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.jms.TextMessage;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.io.StringReader;

@Service
public class InventoryJmsListenerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private final String TOPIC = "demo1";

    private final ObjectMapper objectMapper = new ObjectMapper();

    @JmsListener(destination = "inventory.queue")
    public void consume(TextMessage message) {

        try {

            String xml = message.getText();

            JAXBContext context =
                    JAXBContext.newInstance(InventoryDto.class);

            Unmarshaller unmarshaller =
                    context.createUnmarshaller();

            InventoryDto dto =
                    (InventoryDto) unmarshaller.unmarshal(
                            new StringReader(xml));

            System.out.println("FROM JMS : " + dto.getItemId());

            // DTO → JSON
            String json = objectMapper.writeValueAsString(dto);

            // SEND JSON TO KAFKA
            kafkaTemplate.send(TOPIC, dto.getItemId(), json);

            System.out.println("SENT TO KAFKA : " + json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}