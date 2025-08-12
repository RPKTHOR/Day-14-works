package com.example.productserviceCM.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.productserviceCM.entity.Product;
import com.example.productserviceCM.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired private ProductRepository repo;

    public Product addProduct(Product p) { return repo.save(p); }
    public Product getProduct(String id) { return repo.findById(id).orElse(null); }
    public List<Product> getAll() { return repo.findAll(); }

    public void reduceStock(String id, int qty) {
        Product p = repo.findById(id).orElse(null);
        if (p != null && p.getStock() >= qty) {
            p.setStock(p.getStock() - qty);
            repo.save(p);
        }
    }
}
