package com.pos.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.pos.app.dto.CategoryRequest;
import com.pos.app.dto.CategoryResponse;

public interface CategoryService {
    
    
   CategoryResponse add(CategoryRequest req, MultipartFile image);

   List<CategoryResponse> fetchCategoryList();


   CategoryResponse updateCategory(String categoryId, CategoryRequest req, MultipartFile image);

   void deleteCategory(String categoryId);
}
