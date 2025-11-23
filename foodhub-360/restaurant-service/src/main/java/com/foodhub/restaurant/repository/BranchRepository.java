package com.foodhub.restaurant.repository;

import com.foodhub.restaurant.model.Branch;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BranchRepository extends MongoRepository<Branch, String> {
    
    List<Branch> findByRestaurantId(String restaurantId);
    
    List<Branch> findByRestaurantIdAndIsActiveTrue(String restaurantId);
    
    Optional<Branch> findByIdAndRestaurantId(String id, String restaurantId);
    
    @Query("{ 'address.city': ?0, 'isActive': true }")
    List<Branch> findByCityAndActive(String city);
    
    long countByRestaurantId(String restaurantId);
    
    long countByRestaurantIdAndIsActiveTrue(String restaurantId);
}

