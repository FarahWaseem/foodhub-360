package com.foodhub.restaurant.service;

import com.foodhub.restaurant.dto.CategoryDTO;
import com.foodhub.restaurant.exception.ResourceNotFoundException;
import com.foodhub.restaurant.model.Category;
import com.foodhub.restaurant.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryService {
    
    private final CategoryRepository categoryRepository;
    
    @Transactional
    @CacheEvict(value = "categories", key = "#categoryDTO.restaurantId")
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        log.info("Creating new category: {} for restaurant: {}", categoryDTO.getName(), categoryDTO.getRestaurantId());
        
        // Check if category name already exists for this restaurant
        if (categoryRepository.existsByRestaurantIdAndName(categoryDTO.getRestaurantId(), categoryDTO.getName())) {
            throw new IllegalArgumentException("Category with name '" + categoryDTO.getName() + "' already exists for this restaurant");
        }
        
        Category category = mapToEntity(categoryDTO);
        category.setIsActive(true);
        
        Category savedCategory = categoryRepository.save(category);
        log.info("Category created successfully with ID: {}", savedCategory.getId());
        
        return mapToDTO(savedCategory);
    }
    
    @Cacheable(value = "categories", key = "#restaurantId")
    public List<CategoryDTO> getCategoriesByRestaurant(String restaurantId) {
        log.info("Fetching categories for restaurant: {}", restaurantId);
        return categoryRepository.findByRestaurantIdOrderByDisplayOrderAsc(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<CategoryDTO> getActiveCategoriesByRestaurant(String restaurantId) {
        log.info("Fetching active categories for restaurant: {}", restaurantId);
        return categoryRepository.findByRestaurantIdAndIsActiveTrue(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public CategoryDTO getCategoryById(String id) {
        log.info("Fetching category with ID: {}", id);
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        return mapToDTO(category);
    }
    
    @Transactional
    @CacheEvict(value = "categories", key = "#categoryDTO.restaurantId")
    public CategoryDTO updateCategory(String id, CategoryDTO categoryDTO) {
        log.info("Updating category with ID: {}", id);
        
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        
        category.setName(categoryDTO.getName());
        category.setDescription(categoryDTO.getDescription());
        category.setDisplayOrder(categoryDTO.getDisplayOrder());
        
        if (categoryDTO.getImageUrl() != null) {
            category.setImageUrl(categoryDTO.getImageUrl());
        }
        
        Category updatedCategory = categoryRepository.save(category);
        log.info("Category updated successfully");
        
        return mapToDTO(updatedCategory);
    }
    
    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public void deleteCategory(String id) {
        log.info("Deleting category with ID: {}", id);
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        
        categoryRepository.delete(category);
        log.info("Category deleted successfully");
    }
    
    @Transactional
    @CacheEvict(value = "categories", allEntries = true)
    public CategoryDTO toggleCategoryStatus(String id) {
        log.info("Toggling status for category: {}", id);
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with ID: " + id));
        
        category.setIsActive(!category.getIsActive());
        Category updatedCategory = categoryRepository.save(category);
        
        return mapToDTO(updatedCategory);
    }
    
    private CategoryDTO mapToDTO(Category category) {
        return CategoryDTO.builder()
            .id(category.getId())
            .restaurantId(category.getRestaurantId())
            .name(category.getName())
            .description(category.getDescription())
            .imageUrl(category.getImageUrl())
            .displayOrder(category.getDisplayOrder())
            .isActive(category.getIsActive())
            .createdAt(category.getCreatedAt())
            .updatedAt(category.getUpdatedAt())
            .build();
    }
    
    private Category mapToEntity(CategoryDTO dto) {
        return Category.builder()
            .restaurantId(dto.getRestaurantId())
            .name(dto.getName())
            .description(dto.getDescription())
            .imageUrl(dto.getImageUrl())
            .displayOrder(dto.getDisplayOrder())
            .isActive(dto.getIsActive())
            .build();
    }
}

