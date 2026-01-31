package com.example.kafka.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafka.services.KafkaManager;

@RestController
public class MessageController {

	private final KafkaManager kafkaManager;
	
	public MessageController(KafkaManager kafkaManager) {
		this.kafkaManager = kafkaManager;
	}
	
	@GetMapping("/send")
	public String send(@RequestParam("msg") String msg) {
		kafkaManager.sendMessage(msg);
		
		return "Message Queued!";
	}
}
