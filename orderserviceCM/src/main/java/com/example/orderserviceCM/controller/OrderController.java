package com.example.orderserviceCM.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.orderserviceCM.entity.Order;
import com.example.orderserviceCM.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired private OrderService service;

    @PostMapping
    public Order place(@RequestBody Map<String, Object> req) {
        String productId = (String) req.get("productId");
        int qty = (int) req.get("quantity");
        return service.placeOrder(productId, qty);
    }
}
