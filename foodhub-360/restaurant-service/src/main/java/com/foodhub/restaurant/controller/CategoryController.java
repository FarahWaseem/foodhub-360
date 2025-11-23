package com.foodhub.restaurant.controller;

import com.foodhub.restaurant.dto.CategoryDTO;
import com.foodhub.restaurant.service.CategoryService;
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
@RequestMapping("/categories")
@RequiredArgsConstructor
@Tag(name = "Category Management", description = "APIs for managing menu categories")
@CrossOrigin(origins = "${cors.allowed-origins}", allowCredentials = "true")
public class CategoryController {
    
    private final CategoryService categoryService;
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Create a new category", description = "Create a new menu category")
    public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
        CategoryDTO created = categoryService.createCategory(categoryDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @GetMapping("/restaurant/{restaurantId}")
    @Operation(summary = "Get categories by restaurant", description = "Get all categories for a specific restaurant")
    public ResponseEntity<List<CategoryDTO>> getCategoriesByRestaurant(@PathVariable String restaurantId) {
        List<CategoryDTO> categories = categoryService.getCategoriesByRestaurant(restaurantId);
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/restaurant/{restaurantId}/active")
    @Operation(summary = "Get active categories", description = "Get all active categories for a specific restaurant")
    public ResponseEntity<List<CategoryDTO>> getActiveCategoriesByRestaurant(@PathVariable String restaurantId) {
        List<CategoryDTO> categories = categoryService.getActiveCategoriesByRestaurant(restaurantId);
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get category by ID", description = "Get detailed information about a specific category")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable String id) {
        CategoryDTO category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Update category", description = "Update category information")
    public ResponseEntity<CategoryDTO> updateCategory(
            @PathVariable String id,
            @Valid @RequestBody CategoryDTO categoryDTO) {
        CategoryDTO updated = categoryService.updateCategory(id, categoryDTO);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Delete category", description = "Delete a category")
    public ResponseEntity<Void> deleteCategory(@PathVariable String id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/toggle-status")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Toggle category status", description = "Activate/Deactivate a category")
    public ResponseEntity<CategoryDTO> toggleCategoryStatus(@PathVariable String id) {
        CategoryDTO updated = categoryService.toggleCategoryStatus(id);
        return ResponseEntity.ok(updated);
    }
}

