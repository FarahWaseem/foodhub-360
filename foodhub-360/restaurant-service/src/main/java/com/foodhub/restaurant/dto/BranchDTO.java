package com.foodhub.restaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchDTO {
    
    private String id;
    
    @NotBlank(message = "Restaurant ID is required")
    private String restaurantId;
    
    @NotBlank(message = "Branch name is required")
    @Size(min = 2, max = 100)
    private String name;
    
    @NotNull(message = "Address is required")
    private RestaurantDTO.AddressDTO address;
    
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    
    @Email
    private String email;
    
    @NotNull(message = "Operating hours are required")
    private RestaurantDTO.OperatingHoursDTO operatingHours;
    
    private Boolean isActive;
    
    private String managerId;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}

