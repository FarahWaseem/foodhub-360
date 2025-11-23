package com.foodhub.restaurant.controller;

import com.foodhub.restaurant.dto.BranchDTO;
import com.foodhub.restaurant.service.BranchService;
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
@RequestMapping("/branches")
@RequiredArgsConstructor
@Tag(name = "Branch Management", description = "APIs for managing restaurant branches")
@CrossOrigin(origins = "${cors.allowed-origins}", allowCredentials = "true")
public class BranchController {
    
    private final BranchService branchService;
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Create a new branch", description = "Create a new restaurant branch")
    public ResponseEntity<BranchDTO> createBranch(@Valid @RequestBody BranchDTO branchDTO) {
        BranchDTO created = branchService.createBranch(branchDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @GetMapping("/restaurant/{restaurantId}")
    @Operation(summary = "Get branches by restaurant", description = "Get all branches for a specific restaurant")
    public ResponseEntity<List<BranchDTO>> getBranchesByRestaurant(@PathVariable String restaurantId) {
        List<BranchDTO> branches = branchService.getBranchesByRestaurant(restaurantId);
        return ResponseEntity.ok(branches);
    }
    
    @GetMapping("/restaurant/{restaurantId}/active")
    @Operation(summary = "Get active branches", description = "Get all active branches for a specific restaurant")
    public ResponseEntity<List<BranchDTO>> getActiveBranchesByRestaurant(@PathVariable String restaurantId) {
        List<BranchDTO> branches = branchService.getActiveBranchesByRestaurant(restaurantId);
        return ResponseEntity.ok(branches);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get branch by ID", description = "Get detailed information about a specific branch")
    public ResponseEntity<BranchDTO> getBranchById(@PathVariable String id) {
        BranchDTO branch = branchService.getBranchById(id);
        return ResponseEntity.ok(branch);
    }
    
    @GetMapping("/city/{city}")
    @Operation(summary = "Get branches by city", description = "Get all active branches in a specific city")
    public ResponseEntity<List<BranchDTO>> getBranchesByCity(@PathVariable String city) {
        List<BranchDTO> branches = branchService.getBranchesByCity(city);
        return ResponseEntity.ok(branches);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Update branch", description = "Update branch information")
    public ResponseEntity<BranchDTO> updateBranch(
            @PathVariable String id,
            @Valid @RequestBody BranchDTO branchDTO) {
        BranchDTO updated = branchService.updateBranch(id, branchDTO);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Delete branch", description = "Delete a branch")
    public ResponseEntity<Void> deleteBranch(@PathVariable String id) {
        branchService.deleteBranch(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/toggle-status")
    @PreAuthorize("hasAnyRole('ADMIN', 'RESTAURANT_OWNER')")
    @Operation(summary = "Toggle branch status", description = "Activate/Deactivate a branch")
    public ResponseEntity<BranchDTO> toggleBranchStatus(@PathVariable String id) {
        BranchDTO updated = branchService.toggleBranchStatus(id);
        return ResponseEntity.ok(updated);
    }
}

