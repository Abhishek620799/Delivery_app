package com.zomato.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.zomato.Entity.Restaurant;

public interface RestaurantRepository extends MongoRepository<Restaurant, String> {

    Optional<Restaurant> findByName(String name);

    boolean existsByName(String name);

//    void deleteByName(String name);

    // Custom method to find all non-deleted restaurants
    List<Restaurant> findByDeletedFalse();
}
