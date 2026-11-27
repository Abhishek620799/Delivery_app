package com.zomato.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zomato.DAO.IFoodItemDao;
import com.zomato.DTO.foodItems.FoodItemRequestDto;
import com.zomato.DTO.foodItems.FoodItemsUpdateRequestDto;
import com.zomato.Entity.FoodItem;

@Service
public class FoodItemService {

    @Autowired
    private IFoodItemDao foodItemDao;

    public String addFoodItem(FoodItemRequestDto req) {
        FoodItem foodItem = new FoodItem();
        foodItem.setName(req.getName());
        foodItem.setPrice(req.getPrice());
        foodItem.setDescription(req.getDescription());
        foodItem.setRestaurantId(req.getRestaurantId());
        foodItemDao.save(foodItem);
        return "Food item added successfully!";
    }

    public String updateFoodItem(String name, FoodItemsUpdateRequestDto req) {
        Optional<FoodItem> optional = foodItemDao.findByName(name);
        if (optional.isPresent()) {
            FoodItem item = optional.get();
            item.setPrice(req.getPrice());
            item.setDescription(req.getDescription());
            foodItemDao.save(item);
            return "Food item updated successfully!";
        }
        return "Food item not found!";
    }

    public String deleteFoodItem(String name) {
        foodItemDao.deleteByName(name);
        return "Food item deleted successfully!";
    }

    public String softDeleteFoodItemByName(String name) {
        foodItemDao.softDeleteByName(name);
        return "Food item soft-deleted successfully!";
    }

    public List<FoodItem> getAllActiveFoodItems() {
        return foodItemDao.findAllActive();
    }

    public List<FoodItem> getFoodItemsByRestaurant(String restaurantId) {
        return foodItemDao.findByRestaurantId(restaurantId);
    }
}
