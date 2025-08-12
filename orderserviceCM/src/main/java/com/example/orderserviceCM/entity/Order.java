package com.example.orderserviceCM.entity;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;

@Entity
public class Order {
    @Id
    private String id;
    private String productId;
    private int quantity;
    private double totalAmount;
    private String status;
    
    public Order() {}

	public Order(String id, String productId, int quantity, double totalAmount, String status) {
		this.id = id;
		this.productId = productId;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
		this.status = status;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
    
}
