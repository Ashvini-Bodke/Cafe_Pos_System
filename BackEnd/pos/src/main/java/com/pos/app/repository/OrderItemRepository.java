package com.pos.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pos.app.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
}
