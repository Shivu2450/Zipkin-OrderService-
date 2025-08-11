package com.example.zipkinorderservice.model;

public class Order {

	private Long id;
	private String productNAme;
	private double price;
	public Order(Long id, String productNAme, double price) {
		
		this.id = id;
		this.productNAme = productNAme;
		this.price = price;
	}
	public Long getId() {
		return id;
	}
	public String getProductNAme() {
		return productNAme;
	}
	public double getPrice() {
		return price;
	}
	
	
}
