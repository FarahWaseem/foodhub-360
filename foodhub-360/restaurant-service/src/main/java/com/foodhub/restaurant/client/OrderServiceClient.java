package com.foodhub.restaurant.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "order-service", path = "/api/order")
public interface OrderServiceClient {
    
    @GetMapping("/orders/restaurant/{restaurantId}/count")
    Long getOrderCountByRestaurant(@PathVariable("restaurantId") String restaurantId);
    
    @GetMapping("/orders/restaurant/{restaurantId}/stats")
    Map<String, Object> getRestaurantOrderStats(@PathVariable("restaurantId") String restaurantId);
    
    @GetMapping("/orders/menu-item/{menuItemId}/count")
    Long getOrderCountByMenuItem(@PathVariable("menuItemId") String menuItemId);
}

