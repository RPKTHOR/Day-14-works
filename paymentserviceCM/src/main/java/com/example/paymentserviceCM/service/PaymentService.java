package com.example.paymentserviceCM.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.paymentserviceCM.entity.Payment;
import com.example.paymentserviceCM.repository.PaymentRepository;

@Service
public class PaymentService {
    @Autowired private PaymentRepository repo;

    public String process(Payment p) {
        p.setStatus("SUCCESS"); // Simulated
        repo.save(p);
        return "SUCCESS";
    }
}

