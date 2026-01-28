package com.example.demo.model;

public class Order {

	private String orderId;
	private String product;
	private Integer quantity;

	public Order() {}

	public Order(String orderId, String product, Integer quantity) {
		this.orderId = orderId;
		this.product = product;
		this.quantity = quantity;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
}
