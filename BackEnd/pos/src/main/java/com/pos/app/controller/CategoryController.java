package com.pos.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.pos.app.dto.CategoryRequest;
import com.pos.app.dto.CategoryResponse;
import com.pos.app.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor

public class CategoryController {

    private final CategoryService categoryService;

    // ================= ADD CATEGORY =================
    @PostMapping(value = "/admin/categories",
        consumes = {"multipart/form-data"})
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse addCategory(
           @RequestPart("name") String name,
        @RequestPart("description") String description,
        @RequestPart("image") MultipartFile image) {

    CategoryRequest req = new CategoryRequest();
    req.setName(name);
    req.setDescription(description);

    return categoryService.add(req, image);
    }

    // ================= GET ALL =================
    @GetMapping("/categories")
    public List<CategoryResponse> fetchCategories() {
        return categoryService.fetchCategoryList();
    }

    // ================= UPDATE =================
   @PutMapping(value = "/admin/categories/{categoryId}", consumes = "multipart/form-data")
   public CategoryResponse updateCategory(
        @PathVariable String categoryId,
        @RequestPart("name") String name,
        @RequestPart("description") String description,
        @RequestPart(value = "image", required = false) MultipartFile image
) {
    try {
        CategoryRequest req = new CategoryRequest();
        req.setName(name);
        req.setDescription(description);

        return categoryService.updateCategory(categoryId, req, image);
    } catch (Exception e) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
    }
}


    // ================= DELETE =================
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/admin/categories/{categoryId}")
    public void deleteCategory(@PathVariable String categoryId) {
        try {
            categoryService.deleteCategory(categoryId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
