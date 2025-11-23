package com.foodhub.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@FeignClient(name = "restaurant-service", path = "/api/restaurant")
public interface RestaurantServiceClient {
    
    @GetMapping("/restaurants/{id}")
    Map<String, Object> getRestaurantById(@PathVariable("id") String id);
    
    @GetMapping("/menu-items/{id}")
    Map<String, Object> getMenuItemById(@PathVariable("id") String id);
    
    @GetMapping("/menu-items/restaurant/{restaurantId}/available")
    List<Map<String, Object>> getAvailableMenuItemsByRestaurant(@PathVariable("restaurantId") String restaurantId);
    
    @GetMapping("/restaurants/{id}/validate")
    Boolean validateRestaurant(@PathVariable("id") String id);
    
    @GetMapping("/menu-items/{id}/validate")
    Boolean validateMenuItem(@PathVariable("id") String id);
}

