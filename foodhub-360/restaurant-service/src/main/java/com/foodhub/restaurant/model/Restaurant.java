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
@Document(collection = "restaurants")
public class Restaurant {

    @Id
    private String id;

    @NotBlank(message = "Restaurant name is required")
    @Size(min = 2, max = 100, message = "Restaurant name must be between 2 and 100 characters")
    @Indexed
    private String name;

    @NotBlank(message = "Description is required")
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotBlank(message = "Owner ID is required")
    @Indexed
    private String ownerId;

    private String logoUrl;

    private String coverImageUrl;

    @NotNull(message = "Cuisine type is required")
    private List<String> cuisineTypes;

    @NotNull(message = "Phone number is required")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone number format")
    private String phoneNumber;

    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Address is required")
    private Address address;

    @NotNull(message = "Operating hours are required")
    private OperatingHours operatingHours;

    @Min(value = 0, message = "Minimum order amount cannot be negative")
    private Double minimumOrder;

    @Min(value = 0, message = "Delivery fee cannot be negative")
    private Double deliveryFee;

    @Min(value = 0, message = "Estimated delivery time cannot be negative")
    private Integer estimatedDeliveryTime; // in minutes

    @Min(value = 0, message = "Rating cannot be negative")
    @Max(value = 5, message = "Rating cannot exceed 5")
    private Double rating;

    @Min(value = 0, message = "Total reviews cannot be negative")
    private Integer totalReviews;

    private Boolean isActive;

    private Boolean isFeatured;

    private Boolean acceptsOnlinePayment;

    private Boolean acceptsCashOnDelivery;

    private List<String> tags; // e.g., "Fast Food", "Healthy", "Vegan"

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Address {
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
    public static class OperatingHours {
        private DayHours monday;
        private DayHours tuesday;
        private DayHours wednesday;
        private DayHours thursday;
        private DayHours friday;
        private DayHours saturday;
        private DayHours sunday;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DayHours {
        private Boolean isOpen;
        private String openTime; // e.g., "09:00"
        private String closeTime; // e.g., "22:00"
    }
}

