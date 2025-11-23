package com.foodhub.restaurant.repository;

import com.foodhub.restaurant.model.Restaurant;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantRepository extends MongoRepository<Restaurant, String> {
    
    List<Restaurant> findByIsActiveTrue();
    
    List<Restaurant> findByOwnerId(String ownerId);
    
    Optional<Restaurant> findByIdAndIsActiveTrue(String id);
    
    List<Restaurant> findByNameContainingIgnoreCase(String name);
    
    List<Restaurant> findByCuisineTypesIn(List<String> cuisineTypes);
    
    List<Restaurant> findByIsFeaturedTrue();
    
    @Query("{ 'address.city': ?0, 'isActive': true }")
    List<Restaurant> findByCityAndActive(String city);
    
    @Query("{ 'rating': { $gte: ?0 }, 'isActive': true }")
    List<Restaurant> findByRatingGreaterThanEqual(Double rating);
    
    long countByOwnerId(String ownerId);
}

