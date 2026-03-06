package com.pos.app.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.pos.app.dto.ItemRequest;
import com.pos.app.dto.ItemResponse;
import com.pos.app.model.Category;
import com.pos.app.model.Items;
import com.pos.app.repository.CategoryRepository;
import com.pos.app.repository.ItemRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {


    private final CloudinaryService cloudinaryService;
    private final CategoryRepository categoryRepository;
    private final ItemRepository itemRepository;

    @Override
    public ItemResponse add(ItemRequest request,MultipartFile file){
     
        String imageUrl = cloudinaryService.uploadImage(file);

        Items newItem = convertToEntity(request);

       Category existingCategory =  categoryRepository.findByCategoryId(request.getCategoryId())
        .orElseThrow(()-> new RuntimeException("category not found : "+request.getCategoryId()));

        newItem.setCategory(existingCategory);
        newItem.setImgUrl(imageUrl);
        
      newItem =   itemRepository.save(newItem);
 
      return  convertToResponse(newItem);

    
    }

    private Items convertToEntity(ItemRequest request){

     return Items.builder()
        .itemId(UUID.randomUUID().toString())
        .name(request.getName())
        .description(request.getDescription())
        .price(request.getPrice())
        .build();

    }

    private ItemResponse convertToResponse(Items newItem){


     return    ItemResponse.builder()
        .itemId(newItem.getItemId())
        .name(newItem.getName())
        .description(newItem.getDescription())
        .price(newItem.getPrice())
        .imgUrl(newItem.getImgUrl())
        .categoryId(newItem.getCategory().getCategoryId())
        .createdAt(newItem.getCreatedAt())
        .updatedAt(newItem.getUpdatedAt())
        .build();
    }


      @Override
  public  List<ItemResponse> fetchItems(){
    return itemRepository.findAll()
    .stream()
    .map(itemEntity -> convertToResponse(itemEntity))
    .collect(Collectors.toList());
  }

 @Override
public void deleteItem(String itemId) {
    Items existingItem = itemRepository.findByItemId(itemId)
            .orElseThrow(() -> new RuntimeException("Item not found: " + itemId));

    try {
        // image delete
        cloudinaryService.deleteImage(existingItem.getImgUrl());

        // agar error nahi aayi, DB se delete
        itemRepository.delete(existingItem);

    } catch (Exception e) {
        // agar Cloudinary delete fail hua
        throw new RuntimeException("Unable to delete image from Cloudinary: " + e.getMessage());
    }
}



    
}
