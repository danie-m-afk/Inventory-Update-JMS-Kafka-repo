package com.example.jms_kafka_serviceB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class
JmsKafkaServiceBApplication {

	public static void main(String[] args) {
		SpringApplication.run(JmsKafkaServiceBApplication.class, args);
	}

}
