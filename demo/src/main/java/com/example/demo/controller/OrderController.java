package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Order;
import com.example.demo.producer.OrderProducer;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final OrderProducer producer;
	private final List<Order> orderStore = new ArrayList<>();

	public OrderController(OrderProducer producer) {
		this.producer = producer;
	}

	@GetMapping
	public List<Order> getAllOrders() {
		return orderStore;
	}

	@GetMapping("/place/{orderId}")
	public Order placeOrder(@PathVariable String orderId) {
		Order order = new Order(orderId, "Sample product", 1);
		orderStore.add(order);
		producer.sendOrder(orderId);
		return order;
	}

	@PostMapping
	public Order placeOrder1(@RequestBody Order order) {
		orderStore.add(order);
		producer.sendOrder(order.getOrderId());
		return order;
	}
}
