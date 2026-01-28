package com.example.demo.producer;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

	private final JmsTemplate jmsTemplate;

	public OrderProducer(JmsTemplate jmsTemplate) {
		this.jmsTemplate = jmsTemplate;
	}

	public void sendOrder(String orderId) {
		jmsTemplate.convertAndSend(
				"order-queue",
				"Order placed successfully. OrderId=" + orderId
		);
		System.out.println("Message sent to order-queue");
	}
}
