package com.foodhub.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemDTO {
    
    private String id;
    
    @NotBlank(message = "Restaurant ID is required")
    private String restaurantId;
    
    @NotBlank(message = "Category ID is required")
    private String categoryId;
    
    @NotBlank(message = "Item name is required")
    @Size(min = 2, max = 100)
    private String name;
    
    @NotBlank(message = "Description is required")
    @Size(max = 500)
    private String description;
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private Double price;
    
    @DecimalMin(value = "0.0")
    private Double discountPrice;
    
    private String imageUrl;
    
    private List<String> images;
    
    private Boolean isAvailable;
    
    private Boolean isVegetarian;
    
    private Boolean isVegan;
    
    private Boolean isGlutenFree;
    
    private Boolean isSpicy;
    
    private List<String> allergens;
    
    private NutritionalInfoDTO nutritionalInfo;
    
    private Integer preparationTime;
    
    private List<VariantDTO> variants;
    
    private List<AddOnDTO> addOns;
    
    @Min(0)
    @Max(5)
    private Double rating;
    
    @Min(0)
    private Integer totalOrders;
    
    private Integer displayOrder;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class NutritionalInfoDTO {
        private Integer calories;
        private Double protein;
        private Double carbohydrates;
        private Double fat;
        private Double fiber;
        private Double sodium;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VariantDTO {
        private String id;
        private String name;
        private Double price;
        private Boolean isAvailable;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddOnDTO {
        private String id;
        private String name;
        private Double price;
        private Boolean isAvailable;
    }
}

