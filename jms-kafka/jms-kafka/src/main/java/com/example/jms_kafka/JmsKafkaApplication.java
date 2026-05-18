package com.example.jms_kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class JmsKafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(JmsKafkaApplication.class, args);
	}
}
