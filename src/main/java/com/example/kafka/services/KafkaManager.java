package com.example.kafka.services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaManager {

	private final KafkaTemplate<String, String> kafkaTemplate;
	private static final String TOPIC = "fresh-topic";
	
	public KafkaManager(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	//producer logic
	public void sendMessage(String message) {
		System.out.println("Sending Message : " + message);
		kafkaTemplate.send(TOPIC, message);
	}
	
	//Consumer logic
	@KafkaListener(topics = TOPIC, groupId = "fresh group")
	public void consume(String message) {
		System.out.println("Just Received : "+ message);
	}
}
