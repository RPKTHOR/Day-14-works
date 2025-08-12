package com.example.orderserviceCM.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.orderserviceCM.entity.Order;

public interface OrderRepository extends JpaRepository<Order, String> {}

