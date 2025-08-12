package com.example.orderserviceCM.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.orderserviceCM.DTO.PaymentRequest;

@FeignClient("payment-service")
public interface PaymentClient {
    @PostMapping("/payments")
    String processPayment(@RequestBody PaymentRequest request);
}