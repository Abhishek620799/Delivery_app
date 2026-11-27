package com.zomato.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.zomato.Entity.FoodItem;
import com.zomato.Entity.Restaurant;
import com.zomato.GlobalExceptionHandler.UserException;
import com.zomato.Repository.FoodItemRepository;

@Repository
public class FoodItemDaoImpl implements IFoodItemDao {

	@Autowired
	private FoodItemRepository foodItemRepository;

	@Override
	public void save(FoodItem foodItem) {
		foodItemRepository.save(foodItem);
	}

	@Override
	public void deleteByName(String name) {
		FoodItem foodItem = foodItemRepository.findByName(name)
				.orElseThrow(() -> new UserException("Food not found with name: " + name));
		foodItemRepository.delete(foodItem);
	} 

	@Override
	public void softDeleteByName(String name) {
		Optional<FoodItem> optionalFood = foodItemRepository.findByName(name);
		if (optionalFood.isPresent()) {
			FoodItem foodItem = optionalFood.get();
			foodItem.setDeleted(true);
			foodItemRepository.save(foodItem);
		}
	}

	@Override
	public Optional<FoodItem> findByName(String name) {
		return foodItemRepository.findByName(name);
	}

	@Override
	public List<FoodItem> findAll() {
		return foodItemRepository.findAll();
	} 

	@Override 
	public List<FoodItem> findAllActive() {
		return foodItemRepository.findByDeletedFalse();
	} 

	@Override
	public List<FoodItem> findByRestaurantId(String restaurantId) {
		return foodItemRepository.findByRestaurantIdAndDeletedFalse(restaurantId);
	}
}
