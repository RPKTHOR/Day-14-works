package com.example.paymentserviceCM.entity;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;

@Entity
public class Payment {
    @Id
    private String orderId;
    private double amount;
    private String paymentMethod;
    private String status;
    
    public Payment() {}

	public Payment(String orderId, double amount, String paymentMethod, String status) {
		super();
		this.orderId = orderId;
		this.amount = amount;
		this.paymentMethod = paymentMethod;
		this.status = status;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
}

