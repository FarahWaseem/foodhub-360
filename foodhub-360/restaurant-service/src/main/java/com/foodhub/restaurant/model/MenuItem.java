package com.foodhub.restaurant.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "menu_items")
public class MenuItem {

    @Id
    private String id;

    @NotBlank(message = "Restaurant ID is required")
    @Indexed
    private String restaurantId;

    @NotBlank(message = "Category ID is required")
    @Indexed
    private String categoryId;

    @NotBlank(message = "Item name is required")
    @Size(min = 2, max = 100, message = "Item name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Description is required")
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private Double price;

    @DecimalMin(value = "0.0", message = "Discount price cannot be negative")
    private Double discountPrice;

    private String imageUrl;

    private List<String> images; // Multiple images

    private Boolean isAvailable;

    private Boolean isVegetarian;

    private Boolean isVegan;

    private Boolean isGlutenFree;

    private Boolean isSpicy;

    private List<String> allergens; // e.g., "Nuts", "Dairy", "Eggs"

    private NutritionalInfo nutritionalInfo;

    private Integer preparationTime; // in minutes

    private List<Variant> variants; // e.g., Size options (Small, Medium, Large)

    private List<AddOn> addOns; // e.g., Extra cheese, Extra sauce

    @Min(value = 0, message = "Rating cannot be negative")
    @Max(value = 5, message = "Rating cannot exceed 5")
    private Double rating;

    @Min(value = 0, message = "Total orders cannot be negative")
    private Integer totalOrders;

    private Integer displayOrder;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class NutritionalInfo {
        private Integer calories;
        private Double protein; // in grams
        private Double carbohydrates; // in grams
        private Double fat; // in grams
        private Double fiber; // in grams
        private Double sodium; // in mg
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Variant {
        private String id;
        private String name; // e.g., "Small", "Medium", "Large"
        private Double price;
        private Boolean isAvailable;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddOn {
        private String id;
        private String name; // e.g., "Extra Cheese"
        private Double price;
        private Boolean isAvailable;
    }
}

