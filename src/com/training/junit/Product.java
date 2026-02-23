package com.training.junit;
import lombok.AllArgsConstructor;
import lombok.Data;
@Data

public class Product {
	public Product(Long id, String name, double price, int stock) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.stock = stock;
	}
	private Long id;
	private String name;
	private double price;
	private int stock;
	public void reduceStock(int quantity) {
		if(quantity>stock){
			throw new IllegalArgumentException("Insufficient Stock");
		}
		this.stock -=quantity;
	}
}
