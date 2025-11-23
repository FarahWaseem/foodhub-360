package com.foodhub.restaurant.service;

import com.foodhub.restaurant.dto.RestaurantDTO;
import com.foodhub.restaurant.exception.ResourceNotFoundException;
import com.foodhub.restaurant.model.Restaurant;
import com.foodhub.restaurant.repository.RestaurantRepository;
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
public class RestaurantService {
    
    private final RestaurantRepository restaurantRepository;
    
    @Transactional
    public RestaurantDTO createRestaurant(RestaurantDTO restaurantDTO) {
        log.info("Creating new restaurant: {}", restaurantDTO.getName());
        
        Restaurant restaurant = mapToEntity(restaurantDTO);
        restaurant.setIsActive(true);
        restaurant.setRating(0.0);
        restaurant.setTotalReviews(0);
        
        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        log.info("Restaurant created successfully with ID: {}", savedRestaurant.getId());
        
        return mapToDTO(savedRestaurant);
    }
    
    @Cacheable(value = "restaurants", key = "#id")
    public RestaurantDTO getRestaurantById(String id) {
        log.info("Fetching restaurant with ID: {}", id);
        Restaurant restaurant = restaurantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with ID: " + id));
        return mapToDTO(restaurant);
    }
    
    @Cacheable(value = "activeRestaurants")
    public List<RestaurantDTO> getAllActiveRestaurants() {
        log.info("Fetching all active restaurants");
        return restaurantRepository.findByIsActiveTrue()
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<RestaurantDTO> getRestaurantsByOwner(String ownerId) {
        log.info("Fetching restaurants for owner: {}", ownerId);
        return restaurantRepository.findByOwnerId(ownerId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<RestaurantDTO> getFeaturedRestaurants() {
        log.info("Fetching featured restaurants");
        return restaurantRepository.findByIsFeaturedTrue()
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<RestaurantDTO> searchRestaurantsByName(String name) {
        log.info("Searching restaurants by name: {}", name);
        return restaurantRepository.findByNameContainingIgnoreCase(name)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<RestaurantDTO> getRestaurantsByCuisine(List<String> cuisineTypes) {
        log.info("Fetching restaurants by cuisine types: {}", cuisineTypes);
        return restaurantRepository.findByCuisineTypesIn(cuisineTypes)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<RestaurantDTO> getRestaurantsByCity(String city) {
        log.info("Fetching restaurants in city: {}", city);
        return restaurantRepository.findByCityAndActive(city)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    @CacheEvict(value = {"restaurants", "activeRestaurants"}, allEntries = true)
    public RestaurantDTO updateRestaurant(String id, RestaurantDTO restaurantDTO) {
        log.info("Updating restaurant with ID: {}", id);
        
        Restaurant restaurant = restaurantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with ID: " + id));
        
        // Update fields
        restaurant.setName(restaurantDTO.getName());
        restaurant.setDescription(restaurantDTO.getDescription());
        restaurant.setCuisineTypes(restaurantDTO.getCuisineTypes());
        restaurant.setPhoneNumber(restaurantDTO.getPhoneNumber());
        restaurant.setEmail(restaurantDTO.getEmail());
        restaurant.setAddress(mapToAddressEntity(restaurantDTO.getAddress()));
        restaurant.setOperatingHours(mapToOperatingHoursEntity(restaurantDTO.getOperatingHours()));
        restaurant.setMinimumOrder(restaurantDTO.getMinimumOrder());
        restaurant.setDeliveryFee(restaurantDTO.getDeliveryFee());
        restaurant.setEstimatedDeliveryTime(restaurantDTO.getEstimatedDeliveryTime());
        restaurant.setAcceptsOnlinePayment(restaurantDTO.getAcceptsOnlinePayment());
        restaurant.setAcceptsCashOnDelivery(restaurantDTO.getAcceptsCashOnDelivery());
        restaurant.setTags(restaurantDTO.getTags());
        
        if (restaurantDTO.getLogoUrl() != null) {
            restaurant.setLogoUrl(restaurantDTO.getLogoUrl());
        }
        if (restaurantDTO.getCoverImageUrl() != null) {
            restaurant.setCoverImageUrl(restaurantDTO.getCoverImageUrl());
        }
        
        Restaurant updatedRestaurant = restaurantRepository.save(restaurant);
        log.info("Restaurant updated successfully");
        
        return mapToDTO(updatedRestaurant);
    }
    
    @Transactional
    @CacheEvict(value = {"restaurants", "activeRestaurants"}, allEntries = true)
    public void deleteRestaurant(String id) {
        log.info("Deleting restaurant with ID: {}", id);
        Restaurant restaurant = restaurantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with ID: " + id));
        
        restaurant.setIsActive(false);
        restaurantRepository.save(restaurant);
        log.info("Restaurant deactivated successfully");
    }
    
    @Transactional
    @CacheEvict(value = {"restaurants", "activeRestaurants"}, allEntries = true)
    public RestaurantDTO toggleRestaurantStatus(String id) {
        log.info("Toggling status for restaurant: {}", id);
        Restaurant restaurant = restaurantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with ID: " + id));
        
        restaurant.setIsActive(!restaurant.getIsActive());
        Restaurant updatedRestaurant = restaurantRepository.save(restaurant);
        
        return mapToDTO(updatedRestaurant);
    }
    
    // Mapping methods
    private RestaurantDTO mapToDTO(Restaurant restaurant) {
        return RestaurantDTO.builder()
            .id(restaurant.getId())
            .name(restaurant.getName())
            .description(restaurant.getDescription())
            .ownerId(restaurant.getOwnerId())
            .logoUrl(restaurant.getLogoUrl())
            .coverImageUrl(restaurant.getCoverImageUrl())
            .cuisineTypes(restaurant.getCuisineTypes())
            .phoneNumber(restaurant.getPhoneNumber())
            .email(restaurant.getEmail())
            .address(mapToAddressDTO(restaurant.getAddress()))
            .operatingHours(mapToOperatingHoursDTO(restaurant.getOperatingHours()))
            .minimumOrder(restaurant.getMinimumOrder())
            .deliveryFee(restaurant.getDeliveryFee())
            .estimatedDeliveryTime(restaurant.getEstimatedDeliveryTime())
            .rating(restaurant.getRating())
            .totalReviews(restaurant.getTotalReviews())
            .isActive(restaurant.getIsActive())
            .isFeatured(restaurant.getIsFeatured())
            .acceptsOnlinePayment(restaurant.getAcceptsOnlinePayment())
            .acceptsCashOnDelivery(restaurant.getAcceptsCashOnDelivery())
            .tags(restaurant.getTags())
            .createdAt(restaurant.getCreatedAt())
            .updatedAt(restaurant.getUpdatedAt())
            .build();
    }
    
    private Restaurant mapToEntity(RestaurantDTO dto) {
        return Restaurant.builder()
            .name(dto.getName())
            .description(dto.getDescription())
            .ownerId(dto.getOwnerId())
            .logoUrl(dto.getLogoUrl())
            .coverImageUrl(dto.getCoverImageUrl())
            .cuisineTypes(dto.getCuisineTypes())
            .phoneNumber(dto.getPhoneNumber())
            .email(dto.getEmail())
            .address(mapToAddressEntity(dto.getAddress()))
            .operatingHours(mapToOperatingHoursEntity(dto.getOperatingHours()))
            .minimumOrder(dto.getMinimumOrder())
            .deliveryFee(dto.getDeliveryFee())
            .estimatedDeliveryTime(dto.getEstimatedDeliveryTime())
            .isActive(dto.getIsActive())
            .isFeatured(dto.getIsFeatured())
            .acceptsOnlinePayment(dto.getAcceptsOnlinePayment())
            .acceptsCashOnDelivery(dto.getAcceptsCashOnDelivery())
            .tags(dto.getTags())
            .build();
    }
    
    private RestaurantDTO.AddressDTO mapToAddressDTO(Restaurant.Address address) {
        if (address == null) return null;
        return RestaurantDTO.AddressDTO.builder()
            .street(address.getStreet())
            .city(address.getCity())
            .state(address.getState())
            .zipCode(address.getZipCode())
            .country(address.getCountry())
            .latitude(address.getLatitude())
            .longitude(address.getLongitude())
            .build();
    }
    
    private Restaurant.Address mapToAddressEntity(RestaurantDTO.AddressDTO dto) {
        if (dto == null) return null;
        return Restaurant.Address.builder()
            .street(dto.getStreet())
            .city(dto.getCity())
            .state(dto.getState())
            .zipCode(dto.getZipCode())
            .country(dto.getCountry())
            .latitude(dto.getLatitude())
            .longitude(dto.getLongitude())
            .build();
    }
    
    private RestaurantDTO.OperatingHoursDTO mapToOperatingHoursDTO(Restaurant.OperatingHours hours) {
        if (hours == null) return null;
        return RestaurantDTO.OperatingHoursDTO.builder()
            .monday(mapToDayHoursDTO(hours.getMonday()))
            .tuesday(mapToDayHoursDTO(hours.getTuesday()))
            .wednesday(mapToDayHoursDTO(hours.getWednesday()))
            .thursday(mapToDayHoursDTO(hours.getThursday()))
            .friday(mapToDayHoursDTO(hours.getFriday()))
            .saturday(mapToDayHoursDTO(hours.getSaturday()))
            .sunday(mapToDayHoursDTO(hours.getSunday()))
            .build();
    }
    
    private Restaurant.OperatingHours mapToOperatingHoursEntity(RestaurantDTO.OperatingHoursDTO dto) {
        if (dto == null) return null;
        return Restaurant.OperatingHours.builder()
            .monday(mapToDayHoursEntity(dto.getMonday()))
            .tuesday(mapToDayHoursEntity(dto.getTuesday()))
            .wednesday(mapToDayHoursEntity(dto.getWednesday()))
            .thursday(mapToDayHoursEntity(dto.getThursday()))
            .friday(mapToDayHoursEntity(dto.getFriday()))
            .saturday(mapToDayHoursEntity(dto.getSaturday()))
            .sunday(mapToDayHoursEntity(dto.getSunday()))
            .build();
    }
    
    private RestaurantDTO.DayHoursDTO mapToDayHoursDTO(Restaurant.DayHours dayHours) {
        if (dayHours == null) return null;
        return RestaurantDTO.DayHoursDTO.builder()
            .isOpen(dayHours.getIsOpen())
            .openTime(dayHours.getOpenTime())
            .closeTime(dayHours.getCloseTime())
            .build();
    }
    
    private Restaurant.DayHours mapToDayHoursEntity(RestaurantDTO.DayHoursDTO dto) {
        if (dto == null) return null;
        return Restaurant.DayHours.builder()
            .isOpen(dto.getIsOpen())
            .openTime(dto.getOpenTime())
            .closeTime(dto.getCloseTime())
            .build();
    }
}

