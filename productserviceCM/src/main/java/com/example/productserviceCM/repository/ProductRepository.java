package com.example.productserviceCM.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productserviceCM.entity.Product;

public interface ProductRepository extends JpaRepository<Product, String> {}
