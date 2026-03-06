package com.pos.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pos.app.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    
 Optional<Category> findByCategoryId(String categoryId);
    
}
