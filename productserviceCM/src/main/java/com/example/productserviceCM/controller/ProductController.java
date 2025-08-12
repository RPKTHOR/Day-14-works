package com.example.productserviceCM.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.example.productserviceCM.entity.Product;
import com.example.productserviceCM.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired private ProductService service;

    @PostMapping public Product add(@RequestBody Product p) { return service.addProduct(p); }
    @GetMapping("/{id}") public Product get(@PathVariable String id) { return service.getProduct(id); }
    @GetMapping public List<Product> all() { return service.getAll(); }

    @PutMapping("/{id}/reduceStock")
    public void reduce(@PathVariable String id, @RequestParam int qty) {
        service.reduceStock(id, qty);
    }
}
