package com.foodhub.restaurant.controller;

import com.foodhub.restaurant.dto.RestaurantDTO;
import com.foodhub.restaurant.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
@RequiredArgsConstructor
@Tag(name = "Restaurant Management", description = "APIs for managing restaurants")
@CrossOrigin(origins = "${cors.allowed-origins}", allowCredentials = "true")
public class RestaurantController {
    
    private final RestaurantService restaurantService;
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Create a new restaurant", description = "Create a new restaurant (Admin or Owner only)")
    public ResponseEntity<RestaurantDTO> createRestaurant(@Valid @RequestBody RestaurantDTO restaurantDTO) {
        RestaurantDTO created = restaurantService.createRestaurant(restaurantDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get restaurant by ID", description = "Get detailed information about a specific restaurant")
    public ResponseEntity<RestaurantDTO> getRestaurantById(@PathVariable String id) {
        RestaurantDTO restaurant = restaurantService.getRestaurantById(id);
        return ResponseEntity.ok(restaurant);
    }
    
    @GetMapping
    @Operation(summary = "Get all active restaurants", description = "Get a list of all active restaurants")
    public ResponseEntity<List<RestaurantDTO>> getAllActiveRestaurants() {
        List<RestaurantDTO> restaurants = restaurantService.getAllActiveRestaurants();
        return ResponseEntity.ok(restaurants);
    }
    
    @GetMapping("/owner/{ownerId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Get restaurants by owner", description = "Get all restaurants owned by a specific owner")
    public ResponseEntity<List<RestaurantDTO>> getRestaurantsByOwner(@PathVariable String ownerId) {
        List<RestaurantDTO> restaurants = restaurantService.getRestaurantsByOwner(ownerId);
        return ResponseEntity.ok(restaurants);
    }
    
    @GetMapping("/featured")
    @Operation(summary = "Get featured restaurants", description = "Get all featured restaurants")
    public ResponseEntity<List<RestaurantDTO>> getFeaturedRestaurants() {
        List<RestaurantDTO> restaurants = restaurantService.getFeaturedRestaurants();
        return ResponseEntity.ok(restaurants);
    }
    
    @GetMapping("/search")
    @Operation(summary = "Search restaurants by name", description = "Search restaurants by name (case-insensitive)")
    public ResponseEntity<List<RestaurantDTO>> searchRestaurants(@RequestParam String name) {
        List<RestaurantDTO> restaurants = restaurantService.searchRestaurantsByName(name);
        return ResponseEntity.ok(restaurants);
    }
    
    @GetMapping("/cuisine")
    @Operation(summary = "Get restaurants by cuisine", description = "Get restaurants by cuisine types")
    public ResponseEntity<List<RestaurantDTO>> getRestaurantsByCuisine(
            @RequestParam List<String> cuisineTypes) {
        List<RestaurantDTO> restaurants = restaurantService.getRestaurantsByCuisine(cuisineTypes);
        return ResponseEntity.ok(restaurants);
    }
    
    @GetMapping("/city/{city}")
    @Operation(summary = "Get restaurants by city", description = "Get all active restaurants in a specific city")
    public ResponseEntity<List<RestaurantDTO>> getRestaurantsByCity(@PathVariable String city) {
        List<RestaurantDTO> restaurants = restaurantService.getRestaurantsByCity(city);
        return ResponseEntity.ok(restaurants);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Update restaurant", description = "Update restaurant information (Admin or Owner only)")
    public ResponseEntity<RestaurantDTO> updateRestaurant(
            @PathVariable String id,
            @Valid @RequestBody RestaurantDTO restaurantDTO) {
        RestaurantDTO updated = restaurantService.updateRestaurant(id, restaurantDTO);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete restaurant", description = "Deactivate a restaurant (Admin only)")
    public ResponseEntity<Void> deleteRestaurant(@PathVariable String id) {
        restaurantService.deleteRestaurant(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/toggle-status")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Toggle restaurant status", description = "Activate/Deactivate a restaurant")
    public ResponseEntity<RestaurantDTO> toggleRestaurantStatus(@PathVariable String id) {
        RestaurantDTO updated = restaurantService.toggleRestaurantStatus(id);
        return ResponseEntity.ok(updated);
    }
}

