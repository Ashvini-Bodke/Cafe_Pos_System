package com.pos.app.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.pos.app.dto.ItemRequest;
import com.pos.app.dto.ItemResponse;

public interface ItemService {
    
   ItemResponse add(ItemRequest request,MultipartFile file);

   List<ItemResponse> fetchItems();

   void deleteItem(String itemid);

}
