package com.foodhub.customer.controller;

import com.foodhub.customer.dto.CustomerResponse;
import com.foodhub.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Internal controller for inter-service communication.
 * These endpoints bypass authentication for service-to-service calls.
 */
@RestController
@RequestMapping("/internal/customers")
@RequiredArgsConstructor
public class InternalCustomerController {

    private final CustomerService customerService;

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(customerService.getCustomer(customerId));
    }

    @PutMapping("/{customerId}/loyalty")
    public ResponseEntity<CustomerResponse> updateLoyaltyPoints(
            @PathVariable String customerId,
            @RequestParam Integer points) {
        return ResponseEntity.ok(customerService.updateLoyaltyPoints(customerId, points));
    }
}

