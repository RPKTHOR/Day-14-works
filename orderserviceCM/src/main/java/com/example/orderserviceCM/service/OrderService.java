package com.example.orderserviceCM.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.orderserviceCM.DTO.PaymentRequest;
import com.example.orderserviceCM.entity.Order;
import com.example.orderserviceCM.feign.PaymentClient;
import com.example.orderserviceCM.feign.ProductClient;
import com.example.orderserviceCM.repository.OrderRepository;
import com.example.productserviceCM.entity.Product;

@Service
public class OrderService {
    @Autowired private OrderRepository repo;
    @Autowired private ProductClient productClient;
    @Autowired private PaymentClient paymentClient;

    public Order placeOrder(String productId, int qty) {
        Product p = productClient.getProduct(productId);
        if (p != null && p.getStock() >= qty) {
            double total = p.getPrice() * qty;
            Order o = new Order("O" + System.currentTimeMillis(), productId, qty, total, "PENDING_PAYMENT");
            repo.save(o);

            PaymentRequest req = new PaymentRequest(o.getId(), total, "Credit Card");
            String status = paymentClient.processPayment(req);

            if ("SUCCESS".equals(status)) {
                o.setStatus("CONFIRMED");
                repo.save(o);
                productClient.reduceStock(productId, qty);
            }

            return o;
        }
        return null;
    }
}
