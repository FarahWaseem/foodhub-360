package com.foodhub.restaurant.service;

import com.foodhub.restaurant.dto.BranchDTO;
import com.foodhub.restaurant.dto.RestaurantDTO;
import com.foodhub.restaurant.exception.ResourceNotFoundException;
import com.foodhub.restaurant.model.Branch;
import com.foodhub.restaurant.model.Restaurant;
import com.foodhub.restaurant.repository.BranchRepository;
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
public class BranchService {
    
    private final BranchRepository branchRepository;
    
    @Transactional
    @CacheEvict(value = "branches", key = "#branchDTO.restaurantId")
    public BranchDTO createBranch(BranchDTO branchDTO) {
        log.info("Creating new branch: {} for restaurant: {}", branchDTO.getName(), branchDTO.getRestaurantId());
        
        Branch branch = mapToEntity(branchDTO);
        branch.setIsActive(true);
        
        Branch savedBranch = branchRepository.save(branch);
        log.info("Branch created successfully with ID: {}", savedBranch.getId());
        
        return mapToDTO(savedBranch);
    }
    
    @Cacheable(value = "branches", key = "#restaurantId")
    public List<BranchDTO> getBranchesByRestaurant(String restaurantId) {
        log.info("Fetching branches for restaurant: {}", restaurantId);
        return branchRepository.findByRestaurantId(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public List<BranchDTO> getActiveBranchesByRestaurant(String restaurantId) {
        log.info("Fetching active branches for restaurant: {}", restaurantId);
        return branchRepository.findByRestaurantIdAndIsActiveTrue(restaurantId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    public BranchDTO getBranchById(String id) {
        log.info("Fetching branch with ID: {}", id);
        Branch branch = branchRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Branch not found with ID: " + id));
        return mapToDTO(branch);
    }
    
    public List<BranchDTO> getBranchesByCity(String city) {
        log.info("Fetching branches in city: {}", city);
        return branchRepository.findByCityAndActive(city)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }
    
    @Transactional
    @CacheEvict(value = "branches", allEntries = true)
    public BranchDTO updateBranch(String id, BranchDTO branchDTO) {
        log.info("Updating branch with ID: {}", id);
        
        Branch branch = branchRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Branch not found with ID: " + id));
        
        branch.setName(branchDTO.getName());
        branch.setAddress(mapToAddressEntity(branchDTO.getAddress()));
        branch.setPhoneNumber(branchDTO.getPhoneNumber());
        branch.setEmail(branchDTO.getEmail());
        branch.setOperatingHours(mapToOperatingHoursEntity(branchDTO.getOperatingHours()));
        branch.setManagerId(branchDTO.getManagerId());
        
        Branch updatedBranch = branchRepository.save(branch);
        log.info("Branch updated successfully");
        
        return mapToDTO(updatedBranch);
    }
    
    @Transactional
    @CacheEvict(value = "branches", allEntries = true)
    public void deleteBranch(String id) {
        log.info("Deleting branch with ID: {}", id);
        Branch branch = branchRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Branch not found with ID: " + id));
        
        branchRepository.delete(branch);
        log.info("Branch deleted successfully");
    }
    
    @Transactional
    @CacheEvict(value = "branches", allEntries = true)
    public BranchDTO toggleBranchStatus(String id) {
        log.info("Toggling status for branch: {}", id);
        Branch branch = branchRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Branch not found with ID: " + id));
        
        branch.setIsActive(!branch.getIsActive());
        Branch updatedBranch = branchRepository.save(branch);
        
        return mapToDTO(updatedBranch);
    }
    
    // Mapping methods
    private BranchDTO mapToDTO(Branch branch) {
        return BranchDTO.builder()
            .id(branch.getId())
            .restaurantId(branch.getRestaurantId())
            .name(branch.getName())
            .address(mapToAddressDTO(branch.getAddress()))
            .phoneNumber(branch.getPhoneNumber())
            .email(branch.getEmail())
            .operatingHours(mapToOperatingHoursDTO(branch.getOperatingHours()))
            .isActive(branch.getIsActive())
            .managerId(branch.getManagerId())
            .createdAt(branch.getCreatedAt())
            .updatedAt(branch.getUpdatedAt())
            .build();
    }
    
    private Branch mapToEntity(BranchDTO dto) {
        return Branch.builder()
            .restaurantId(dto.getRestaurantId())
            .name(dto.getName())
            .address(mapToAddressEntity(dto.getAddress()))
            .phoneNumber(dto.getPhoneNumber())
            .email(dto.getEmail())
            .operatingHours(mapToOperatingHoursEntity(dto.getOperatingHours()))
            .isActive(dto.getIsActive())
            .managerId(dto.getManagerId())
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

