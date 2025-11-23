package com.foodhub.restaurant.controller;

import com.foodhub.restaurant.dto.MenuItemDTO;
import com.foodhub.restaurant.service.MenuItemService;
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
@RequestMapping("/menu-items")
@RequiredArgsConstructor
@Tag(name = "Menu Item Management", description = "APIs for managing menu items")
@CrossOrigin(origins = "${cors.allowed-origins}", allowCredentials = "true")
public class MenuItemController {
    
    private final MenuItemService menuItemService;
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Create a new menu item", description = "Create a new menu item")
    public ResponseEntity<MenuItemDTO> createMenuItem(@Valid @RequestBody MenuItemDTO menuItemDTO) {
        MenuItemDTO created = menuItemService.createMenuItem(menuItemDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @GetMapping("/restaurant/{restaurantId}")
    @Operation(summary = "Get menu items by restaurant", description = "Get all menu items for a specific restaurant")
    public ResponseEntity<List<MenuItemDTO>> getMenuItemsByRestaurant(@PathVariable String restaurantId) {
        List<MenuItemDTO> menuItems = menuItemService.getMenuItemsByRestaurant(restaurantId);
        return ResponseEntity.ok(menuItems);
    }
    
    @GetMapping("/restaurant/{restaurantId}/available")
    @Operation(summary = "Get available menu items", description = "Get all available menu items for a specific restaurant")
    public ResponseEntity<List<MenuItemDTO>> getAvailableMenuItemsByRestaurant(@PathVariable String restaurantId) {
        List<MenuItemDTO> menuItems = menuItemService.getAvailableMenuItemsByRestaurant(restaurantId);
        return ResponseEntity.ok(menuItems);
    }
    
    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get menu items by category", description = "Get all menu items in a specific category")
    public ResponseEntity<List<MenuItemDTO>> getMenuItemsByCategory(@PathVariable String categoryId) {
        List<MenuItemDTO> menuItems = menuItemService.getMenuItemsByCategory(categoryId);
        return ResponseEntity.ok(menuItems);
    }
    
    @GetMapping("/category/{categoryId}/available")
    @Operation(summary = "Get available items by category", description = "Get all available items in a specific category")
    public ResponseEntity<List<MenuItemDTO>> getAvailableMenuItemsByCategory(@PathVariable String categoryId) {
        List<MenuItemDTO> menuItems = menuItemService.getAvailableMenuItemsByCategory(categoryId);
        return ResponseEntity.ok(menuItems);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get menu item by ID", description = "Get detailed information about a specific menu item")
    public ResponseEntity<MenuItemDTO> getMenuItemById(@PathVariable String id) {
        MenuItemDTO menuItem = menuItemService.getMenuItemById(id);
        return ResponseEntity.ok(menuItem);
    }
    
    @GetMapping("/restaurant/{restaurantId}/search")
    @Operation(summary = "Search menu items", description = "Search menu items by name")
    public ResponseEntity<List<MenuItemDTO>> searchMenuItems(
            @PathVariable String restaurantId,
            @RequestParam String name) {
        List<MenuItemDTO> menuItems = menuItemService.searchMenuItems(restaurantId, name);
        return ResponseEntity.ok(menuItems);
    }
    
    @GetMapping("/restaurant/{restaurantId}/vegetarian")
    @Operation(summary = "Get vegetarian items", description = "Get all vegetarian items for a restaurant")
    public ResponseEntity<List<MenuItemDTO>> getVegetarianItems(@PathVariable String restaurantId) {
        List<MenuItemDTO> menuItems = menuItemService.getVegetarianItems(restaurantId);
        return ResponseEntity.ok(menuItems);
    }
    
    @GetMapping("/restaurant/{restaurantId}/vegan")
    @Operation(summary = "Get vegan items", description = "Get all vegan items for a restaurant")
    public ResponseEntity<List<MenuItemDTO>> getVeganItems(@PathVariable String restaurantId) {
        List<MenuItemDTO> menuItems = menuItemService.getVeganItems(restaurantId);
        return ResponseEntity.ok(menuItems);
    }
    
    @GetMapping("/restaurant/{restaurantId}/price-range")
    @Operation(summary = "Get items by price range", description = "Get items within a specific price range")
    public ResponseEntity<List<MenuItemDTO>> getItemsByPriceRange(
            @PathVariable String restaurantId,
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        List<MenuItemDTO> menuItems = menuItemService.getItemsByPriceRange(restaurantId, minPrice, maxPrice);
        return ResponseEntity.ok(menuItems);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Update menu item", description = "Update menu item information")
    public ResponseEntity<MenuItemDTO> updateMenuItem(
            @PathVariable String id,
            @Valid @RequestBody MenuItemDTO menuItemDTO) {
        MenuItemDTO updated = menuItemService.updateMenuItem(id, menuItemDTO);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Delete menu item", description = "Delete a menu item")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable String id) {
        menuItemService.deleteMenuItem(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/toggle-availability")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Toggle item availability", description = "Make item available/unavailable")
    public ResponseEntity<MenuItemDTO> toggleAvailability(@PathVariable String id) {
        MenuItemDTO updated = menuItemService.toggleAvailability(id);
        return ResponseEntity.ok(updated);
    }
}

