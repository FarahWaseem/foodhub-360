package com.foodhub.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
    
    private String id;
    
    @NotBlank(message = "Restaurant ID is required")
    private String restaurantId;
    
    @NotBlank(message = "Category name is required")
    @Size(min = 2, max = 50)
    private String name;
    
    @Size(max = 200)
    private String description;
    
    private String imageUrl;
    
    private Integer displayOrder;
    
    private Boolean isActive;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}

