package com.zomato.DAO;

import java.util.List;
import java.util.Optional;

import com.zomato.Entity.FoodItem;

public interface IFoodItemDao {

	void save(FoodItem foodItem); // For add/update

	void deleteByName(String name); // Hard delete

	void softDeleteByName(String name); // Set deleted = true

	Optional<FoodItem> findByName(String name); // Get by name

	List<FoodItem> findAll(); // All (including soft deleted)

	List<FoodItem> findAllActive(); // Only deleted = false

	List<FoodItem> findByRestaurantId(String restaurantId); // All active for a restaurant
}
