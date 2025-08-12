package com.example.orderserviceCM.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.productserviceCM.entity.Product;

@FeignClient("product-service")
public interface ProductClient {
    @GetMapping("/products/{id}")
    Product getProduct(@PathVariable String id);

    @PutMapping("/products/{id}/reduceStock")
    void reduceStock(@PathVariable String id, @RequestParam int qty);
}
