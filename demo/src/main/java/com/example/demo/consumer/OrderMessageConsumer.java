package com.example.demo.consumer;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class OrderMessageConsumer {

	@JmsListener(destination = "order-queue")
	public void receiveMessage(String message) {
		System.out.println("Notification Service received");
		System.out.println(message);
		System.out.println("Email / SMS sent to customer");
	}
}
