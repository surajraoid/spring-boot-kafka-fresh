package com.example.kafka;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;

import com.example.kafka.services.KafkaManager;

@SpringBootTest
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
public class KafkaTest {

	@Autowired
	private KafkaManager kafkaManager;
	
	@Test
	void testKafkaFlow() {
		kafkaManager.sendMessage("Hello from Test!");
	}
	
}
