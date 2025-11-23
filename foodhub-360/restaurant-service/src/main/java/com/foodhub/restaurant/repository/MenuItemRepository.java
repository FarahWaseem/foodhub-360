package com.foodhub.restaurant.repository;

import com.foodhub.restaurant.model.MenuItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MenuItemRepository extends MongoRepository<MenuItem, String> {
    
    List<MenuItem> findByRestaurantId(String restaurantId);
    
    List<MenuItem> findByRestaurantIdAndIsAvailableTrue(String restaurantId);
    
    List<MenuItem> findByCategoryId(String categoryId);
    
    List<MenuItem> findByCategoryIdAndIsAvailableTrue(String categoryId);
    
    Optional<MenuItem> findByIdAndRestaurantId(String id, String restaurantId);
    
    List<MenuItem> findByRestaurantIdAndNameContainingIgnoreCase(String restaurantId, String name);
    
    @Query("{ 'restaurantId': ?0, 'isVegetarian': true, 'isAvailable': true }")
    List<MenuItem> findVegetarianItemsByRestaurant(String restaurantId);
    
    @Query("{ 'restaurantId': ?0, 'isVegan': true, 'isAvailable': true }")
    List<MenuItem> findVeganItemsByRestaurant(String restaurantId);
    
    @Query("{ 'restaurantId': ?0, 'price': { $gte: ?1, $lte: ?2 }, 'isAvailable': true }")
    List<MenuItem> findByPriceRange(String restaurantId, Double minPrice, Double maxPrice);
    
    @Query("{ 'categoryId': ?0 }")
    List<MenuItem> findByCategoryIdOrderByDisplayOrderAsc(String categoryId);
    
    long countByRestaurantId(String restaurantId);
    
    long countByCategoryId(String categoryId);
}

