package com.zomato.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.zomato.Entity.FoodItem;

public interface FoodItemRepository extends MongoRepository<FoodItem, String> {

	Optional<FoodItem> findByName(String name);

	void deleteByName(String name);

	List<FoodItem> findByDeletedFalse();

	List<FoodItem> findByRestaurantIdAndDeletedFalse(String restaurantId);
}
