package com.pos.app.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.pos.app.dto.CategoryRequest;
import com.pos.app.dto.CategoryResponse;
import com.pos.app.model.Category;
import com.pos.app.repository.CategoryRepository;
import com.pos.app.repository.ItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CloudinaryService cloudinaryService;
    private final ItemRepository itemRepository;

    // ================= ADD =================
    @Override
    public CategoryResponse add(CategoryRequest req, MultipartFile image) {

        String imageUrl = cloudinaryService.uploadImage(image);

        Category category = Category.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(req.getName())
                .description(req.getDescription())
                .imgUrl(imageUrl)
                .build();

        Category saved = categoryRepository.save(category);
        return convertToResponse(saved);
    }

    // ================= GET =================
    @Override
    public List<CategoryResponse> fetchCategoryList() {
        return categoryRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // ================= UPDATE =================
    @Override
    public CategoryResponse updateCategory(String categoryId, CategoryRequest req, MultipartFile image) {

        Category category = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found: " + categoryId));

        category.setName(req.getName());
        category.setDescription(req.getDescription());

        if (image != null && !image.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(image);
            category.setImgUrl(imageUrl);
        }

        Category updated = categoryRepository.save(category);
        return convertToResponse(updated);
    }

    // ================= DELETE =================
    @Override
    public void deleteCategory(String categoryId) {

        Category category = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found: " + categoryId));

        categoryRepository.delete(category);
    }

    // ================= MAPPER =================
    private CategoryResponse convertToResponse(Category category) {
     Integer itemCount =    itemRepository.countByCategoryId(category.getId());
        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .description(category.getDescription())
                .imgUrl(category.getImgUrl())
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
                .items(itemCount)
                .build();
    }
}
