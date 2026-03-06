package com.pos.app.service;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


@Service
public interface CloudinaryService {

     String uploadImage(MultipartFile file);
      String deleteImage(String publicId);

    
}
