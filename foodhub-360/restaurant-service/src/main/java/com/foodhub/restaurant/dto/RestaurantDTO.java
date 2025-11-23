package com.foodhub.restaurant.dto;

import com.foodhub.restaurant.model.Restaurant;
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
public class RestaurantDTO {
    
    private String id;
    
    @NotBlank(message = "Restaurant name is required")
    @Size(min = 2, max = 100)
    private String name;
    
    @NotBlank(message = "Description is required")
    @Size(max = 500)
    private String description;
    
    private String ownerId;
    
    private String logoUrl;
    
    private String coverImageUrl;
    
    @NotNull(message = "Cuisine type is required")
    private List<String> cuisineTypes;
    
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    
    @Email
    private String email;
    
    @NotNull(message = "Address is required")
    private AddressDTO address;
    
    @NotNull(message = "Operating hours are required")
    private OperatingHoursDTO operatingHours;
    
    @Min(0)
    private Double minimumOrder;
    
    @Min(0)
    private Double deliveryFee;
    
    @Min(0)
    private Integer estimatedDeliveryTime;
    
    @Min(0)
    @Max(5)
    private Double rating;
    
    @Min(0)
    private Integer totalReviews;
    
    private Boolean isActive;
    
    private Boolean isFeatured;
    
    private Boolean acceptsOnlinePayment;
    
    private Boolean acceptsCashOnDelivery;
    
    private List<String> tags;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AddressDTO {
        private String street;
        private String city;
        private String state;
        private String zipCode;
        private String country;
        private Double latitude;
        private Double longitude;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OperatingHoursDTO {
        private DayHoursDTO monday;
        private DayHoursDTO tuesday;
        private DayHoursDTO wednesday;
        private DayHoursDTO thursday;
        private DayHoursDTO friday;
        private DayHoursDTO saturday;
        private DayHoursDTO sunday;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DayHoursDTO {
        private Boolean isOpen;
        private String openTime;
        private String closeTime;
    }
}

