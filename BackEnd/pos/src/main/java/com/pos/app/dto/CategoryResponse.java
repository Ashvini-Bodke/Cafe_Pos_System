package com.pos.app.dto;

import java.sql.Timestamp;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CategoryResponse {
    
    private String categoryId;
    private String name;
    private String description;
    private String imgUrl;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private Integer items;
}
