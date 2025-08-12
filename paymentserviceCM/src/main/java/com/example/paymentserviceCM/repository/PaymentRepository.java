package com.example.paymentserviceCM.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.paymentserviceCM.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, String> {}

