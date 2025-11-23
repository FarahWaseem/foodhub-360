package com.foodhub.restaurant.repository;

import com.foodhub.restaurant.model.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
    
    List<Category> findByRestaurantId(String restaurantId);
    
    List<Category> findByRestaurantIdAndIsActiveTrue(String restaurantId);
    
    Optional<Category> findByIdAndRestaurantId(String id, String restaurantId);
    
    List<Category> findByRestaurantIdOrderByDisplayOrderAsc(String restaurantId);
    
    long countByRestaurantId(String restaurantId);
    
    boolean existsByRestaurantIdAndName(String restaurantId, String name);
}

