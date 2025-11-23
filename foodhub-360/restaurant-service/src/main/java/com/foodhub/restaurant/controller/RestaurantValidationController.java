package com.foodhub.restaurant.controller;

import com.foodhub.restaurant.service.MenuItemService;
import com.foodhub.restaurant.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
@Tag(name = "Restaurant Validation", description = "Internal APIs for service-to-service validation")
@CrossOrigin(origins = "${cors.allowed-origins}", allowCredentials = "true")
public class RestaurantValidationController {
    
    private final RestaurantService restaurantService;
    private final MenuItemService menuItemService;
    
    @GetMapping("/restaurants/{id}/validate")
    @Operation(summary = "Validate restaurant existence", description = "Check if restaurant exists and is active")
    public ResponseEntity<Boolean> validateRestaurant(@PathVariable String id) {
        try {
            restaurantService.getRestaurantById(id);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.ok(false);
        }
    }
    
    @GetMapping("/menu-items/{id}/validate")
    @Operation(summary = "Validate menu item existence", description = "Check if menu item exists and is available")
    public ResponseEntity<Boolean> validateMenuItem(@PathVariable String id) {
        try {
            menuItemService.getMenuItemById(id);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.ok(false);
        }
    }
}

