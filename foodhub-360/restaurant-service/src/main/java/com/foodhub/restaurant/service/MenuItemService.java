package com.foodhub.restaurant.service;

import com.foodhub.restaurant.dto.MenuItemDTO;
import com.foodhub.restaurant.exception.ResourceNotFoundException;
import com.foodhub.restaurant.model.MenuItem;
import com.foodhub.restaurant.repository.MenuItemRepository;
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
public class MenuItemService {
    
    private final MenuItemRepository menuItemRepository;
    
    @Transactional
    @CacheEvict(value = {"menuItems", "categoryItems"}, allEntries = true)
    public MenuItemDTO createMenuItem(MenuItemDTO menuItemDTO) {
        log.info("Creating new menu item: {} for restaurant: {}", menuItemDTO.getName(), menuItemDTO.getRestaurantId());
        
        MenuItem menuItem = mapToEntity(menuItemDTO);
        menuItem.setIsAvailable(true);
        menuItem.setRating(0.0);
        menuItem.setTotalOrders(0);
        
        MenuItem savedMenuItem = menuItemRepository.save(menuItem);
        log.info("Menu item created successfully with ID: {}", savedMenuItem.getId());
        
        return mapToDTO(savedMenuItem);
    }
    
    @Cacheable(value = "menuItems", key = "#restaurantId")
    public List<MenuItemDTO> getMenuItemsByRestaurant(String restaurantId) {
        log.info("Fetching menu items for restaurant: {}", restaurantId);
        return menuItemRepository.findByRestaurantId(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MenuItemDTO> getAvailableMenuItemsByRestaurant(String restaurantId) {
        log.info("Fetching available menu items for restaurant: {}", restaurantId);
        return menuItemRepository.findByRestaurantIdAndIsAvailableTrue(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    @Cacheable(value = "categoryItems", key = "#categoryId")
    public List<MenuItemDTO> getMenuItemsByCategory(String categoryId) {
        log.info("Fetching menu items for category: {}", categoryId);
        return menuItemRepository.findByCategoryIdOrderByDisplayOrderAsc(categoryId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MenuItemDTO> getAvailableMenuItemsByCategory(String categoryId) {
        log.info("Fetching available menu items for category: {}", categoryId);
        return menuItemRepository.findByCategoryIdAndIsAvailableTrue(categoryId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public MenuItemDTO getMenuItemById(String id) {
        log.info("Fetching menu item with ID: {}", id);
        MenuItem menuItem = menuItemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with ID: " + id));
        return mapToDTO(menuItem);
    }
    
    public List<MenuItemDTO> searchMenuItems(String restaurantId, String name) {
        log.info("Searching menu items by name: {} in restaurant: {}", name, restaurantId);
        return menuItemRepository.findByRestaurantIdAndNameContainingIgnoreCase(restaurantId, name)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MenuItemDTO> getVegetarianItems(String restaurantId) {
        log.info("Fetching vegetarian items for restaurant: {}", restaurantId);
        return menuItemRepository.findVegetarianItemsByRestaurant(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MenuItemDTO> getVeganItems(String restaurantId) {
        log.info("Fetching vegan items for restaurant: {}", restaurantId);
        return menuItemRepository.findVeganItemsByRestaurant(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<MenuItemDTO> getItemsByPriceRange(String restaurantId, Double minPrice, Double maxPrice) {
        log.info("Fetching items in price range {} - {} for restaurant: {}", minPrice, maxPrice, restaurantId);
        return menuItemRepository.findByPriceRange(restaurantId, minPrice, maxPrice)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    @CacheEvict(value = {"menuItems", "categoryItems"}, allEntries = true)
    public MenuItemDTO updateMenuItem(String id, MenuItemDTO menuItemDTO) {
        log.info("Updating menu item with ID: {}", id);
        
        MenuItem menuItem = menuItemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with ID: " + id));
        
        menuItem.setName(menuItemDTO.getName());
        menuItem.setDescription(menuItemDTO.getDescription());
        menuItem.setPrice(menuItemDTO.getPrice());
        menuItem.setDiscountPrice(menuItemDTO.getDiscountPrice());
        menuItem.setCategoryId(menuItemDTO.getCategoryId());
        menuItem.setIsVegetarian(menuItemDTO.getIsVegetarian());
        menuItem.setIsVegan(menuItemDTO.getIsVegan());
        menuItem.setIsGlutenFree(menuItemDTO.getIsGlutenFree());
        menuItem.setIsSpicy(menuItemDTO.getIsSpicy());
        menuItem.setAllergens(menuItemDTO.getAllergens());
        menuItem.setPreparationTime(menuItemDTO.getPreparationTime());
        menuItem.setDisplayOrder(menuItemDTO.getDisplayOrder());
        
        if (menuItemDTO.getImageUrl() != null) {
            menuItem.setImageUrl(menuItemDTO.getImageUrl());
        }
        if (menuItemDTO.getImages() != null) {
            menuItem.setImages(menuItemDTO.getImages());
        }
        if (menuItemDTO.getNutritionalInfo() != null) {
            menuItem.setNutritionalInfo(mapToNutritionalInfoEntity(menuItemDTO.getNutritionalInfo()));
        }
        if (menuItemDTO.getVariants() != null) {
            menuItem.setVariants(mapToVariantsEntity(menuItemDTO.getVariants()));
        }
        if (menuItemDTO.getAddOns() != null) {
            menuItem.setAddOns(mapToAddOnsEntity(menuItemDTO.getAddOns()));
        }
        
        MenuItem updatedMenuItem = menuItemRepository.save(menuItem);
        log.info("Menu item updated successfully");
        
        return mapToDTO(updatedMenuItem);
    }
    
    @Transactional
    @CacheEvict(value = {"menuItems", "categoryItems"}, allEntries = true)
    public void deleteMenuItem(String id) {
        log.info("Deleting menu item with ID: {}", id);
        MenuItem menuItem = menuItemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with ID: " + id));
        
        menuItemRepository.delete(menuItem);
        log.info("Menu item deleted successfully");
    }
    
    @Transactional
    @CacheEvict(value = {"menuItems", "categoryItems"}, allEntries = true)
    public MenuItemDTO toggleAvailability(String id) {
        log.info("Toggling availability for menu item: {}", id);
        MenuItem menuItem = menuItemRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with ID: " + id));
        
        menuItem.setIsAvailable(!menuItem.getIsAvailable());
        MenuItem updatedMenuItem = menuItemRepository.save(menuItem);
        
        return mapToDTO(updatedMenuItem);
    }
    
    // Mapping methods
    private MenuItemDTO mapToDTO(MenuItem menuItem) {
        return MenuItemDTO.builder()
            .id(menuItem.getId())
            .restaurantId(menuItem.getRestaurantId())
            .categoryId(menuItem.getCategoryId())
            .name(menuItem.getName())
            .description(menuItem.getDescription())
            .price(menuItem.getPrice())
            .discountPrice(menuItem.getDiscountPrice())
            .imageUrl(menuItem.getImageUrl())
            .images(menuItem.getImages())
            .isAvailable(menuItem.getIsAvailable())
            .isVegetarian(menuItem.getIsVegetarian())
            .isVegan(menuItem.getIsVegan())
            .isGlutenFree(menuItem.getIsGlutenFree())
            .isSpicy(menuItem.getIsSpicy())
            .allergens(menuItem.getAllergens())
            .nutritionalInfo(mapToNutritionalInfoDTO(menuItem.getNutritionalInfo()))
            .preparationTime(menuItem.getPreparationTime())
            .variants(mapToVariantsDTO(menuItem.getVariants()))
            .addOns(mapToAddOnsDTO(menuItem.getAddOns()))
            .rating(menuItem.getRating())
            .totalOrders(menuItem.getTotalOrders())
            .displayOrder(menuItem.getDisplayOrder())
            .createdAt(menuItem.getCreatedAt())
            .updatedAt(menuItem.getUpdatedAt())
            .build();
    }
    
    private MenuItem mapToEntity(MenuItemDTO dto) {
        return MenuItem.builder()
            .restaurantId(dto.getRestaurantId())
            .categoryId(dto.getCategoryId())
            .name(dto.getName())
            .description(dto.getDescription())
            .price(dto.getPrice())
            .discountPrice(dto.getDiscountPrice())
            .imageUrl(dto.getImageUrl())
            .images(dto.getImages())
            .isAvailable(dto.getIsAvailable())
            .isVegetarian(dto.getIsVegetarian())
            .isVegan(dto.getIsVegan())
            .isGlutenFree(dto.getIsGlutenFree())
            .isSpicy(dto.getIsSpicy())
            .allergens(dto.getAllergens())
            .nutritionalInfo(mapToNutritionalInfoEntity(dto.getNutritionalInfo()))
            .preparationTime(dto.getPreparationTime())
            .variants(mapToVariantsEntity(dto.getVariants()))
            .addOns(mapToAddOnsEntity(dto.getAddOns()))
            .displayOrder(dto.getDisplayOrder())
            .build();
    }
    
    private MenuItemDTO.NutritionalInfoDTO mapToNutritionalInfoDTO(MenuItem.NutritionalInfo info) {
        if (info == null) return null;
        return MenuItemDTO.NutritionalInfoDTO.builder()
            .calories(info.getCalories())
            .protein(info.getProtein())
            .carbohydrates(info.getCarbohydrates())
            .fat(info.getFat())
            .fiber(info.getFiber())
            .sodium(info.getSodium())
            .build();
    }
    
    private MenuItem.NutritionalInfo mapToNutritionalInfoEntity(MenuItemDTO.NutritionalInfoDTO dto) {
        if (dto == null) return null;
        return MenuItem.NutritionalInfo.builder()
            .calories(dto.getCalories())
            .protein(dto.getProtein())
            .carbohydrates(dto.getCarbohydrates())
            .fat(dto.getFat())
            .fiber(dto.getFiber())
            .sodium(dto.getSodium())
            .build();
    }
    
    private List<MenuItemDTO.VariantDTO> mapToVariantsDTO(List<MenuItem.Variant> variants) {
        if (variants == null) return null;
        return variants.stream()
            .map(v -> MenuItemDTO.VariantDTO.builder()
                .id(v.getId())
                .name(v.getName())
                .price(v.getPrice())
                .isAvailable(v.getIsAvailable())
                .build())
            .collect(Collectors.toList());
    }
    
    private List<MenuItem.Variant> mapToVariantsEntity(List<MenuItemDTO.VariantDTO> variants) {
        if (variants == null) return null;
        return variants.stream()
            .map(v -> MenuItem.Variant.builder()
                .id(v.getId())
                .name(v.getName())
                .price(v.getPrice())
                .isAvailable(v.getIsAvailable())
                .build())
            .collect(Collectors.toList());
    }
    
    private List<MenuItemDTO.AddOnDTO> mapToAddOnsDTO(List<MenuItem.AddOn> addOns) {
        if (addOns == null) return null;
        return addOns.stream()
            .map(a -> MenuItemDTO.AddOnDTO.builder()
                .id(a.getId())
                .name(a.getName())
                .price(a.getPrice())
                .isAvailable(a.getIsAvailable())
                .build())
            .collect(Collectors.toList());
    }
    
    private List<MenuItem.AddOn> mapToAddOnsEntity(List<MenuItemDTO.AddOnDTO> addOns) {
        if (addOns == null) return null;
        return addOns.stream()
            .map(a -> MenuItem.AddOn.builder()
                .id(a.getId())
                .name(a.getName())
                .price(a.getPrice())
                .isAvailable(a.getIsAvailable())
                .build())
            .collect(Collectors.toList());
    }
}

