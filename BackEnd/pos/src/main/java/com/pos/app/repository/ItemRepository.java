package com.pos.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pos.app.model.Items;

public interface ItemRepository extends JpaRepository<Items, Long> {
    
    Optional<Items>findByItemId(String id);
    Integer countByCategoryId(Long id);
}
