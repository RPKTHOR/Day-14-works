package com.example.paymentserviceCM.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.paymentserviceCM.entity.Payment;
import com.example.paymentserviceCM.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired private PaymentService service;

    @PostMapping
    public String pay(@RequestBody Payment p) {
        return service.process(p);
    }
}
