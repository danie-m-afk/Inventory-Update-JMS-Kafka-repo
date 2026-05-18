package com.example.jms_kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private JmsTemplate jmsTemplate;

    private final String QUEUE = "inventory.queue";

    @PostMapping("/send")
    public String sendToQueue(@RequestBody String xml) {

        jmsTemplate.convertAndSend(QUEUE, xml);

        return "Message sent to JMS Queue";
    }
}
