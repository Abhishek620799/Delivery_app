package com.zomato.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zomato.DTO.foodItems.FoodItemRequestDto;
import com.zomato.DTO.foodItems.FoodItemsUpdateRequestDto;
import com.zomato.Entity.FoodItem;
import com.zomato.Service.FoodItemService;
import com.zomato.Service.RestaurantService;

@RestController
@RequestMapping("/food")
public class FoodItemController {

    @Autowired
    private FoodItemService foodItemService;

    @Autowired
    private RestaurantService restaurantService;

    @PostMapping("/add")
    public ResponseEntity<String> addFoodItem(@RequestBody FoodItemRequestDto req) {
        return ResponseEntity.ok(foodItemService.addFoodItem(req));
    }

    @PostMapping("/add-by-resto-name/{restaurantName}")
    public ResponseEntity<String> addFoodItemUsingRestaurantName(
            @PathVariable String restaurantName,
            @RequestBody FoodItemRequestDto req) {

        String restroId = restaurantService.getRestaurantIdByName(restaurantName);
        req.setRestaurantId(restroId);
        return ResponseEntity.ok(foodItemService.addFoodItem(req));
    }

    @PutMapping("/update/{name}")
    public ResponseEntity<String> updateFoodItem(@PathVariable String name,
                                                 @RequestBody FoodItemsUpdateRequestDto req) {
        return ResponseEntity.ok(foodItemService.updateFoodItem(name, req));
    }

    @DeleteMapping("/delete/{name}")
    public ResponseEntity<String> deleteFoodItem(@PathVariable String name) {
        return ResponseEntity.ok(foodItemService.deleteFoodItem(name));
    }

    @DeleteMapping("/softDelete/{name}")
    public ResponseEntity<String> softDeleteFoodItem(@PathVariable String name) {
        return ResponseEntity.ok(foodItemService.softDeleteFoodItemByName(name));
    }

    @GetMapping("/all")
    public ResponseEntity<List<FoodItem>> getAllActiveFoodItems() {
        return ResponseEntity.ok(foodItemService.getAllActiveFoodItems());
    }

    @GetMapping("/by-restaurant/{restaurantId}")
    public ResponseEntity<List<FoodItem>> getFoodItemsByRestaurant(@PathVariable String restaurantId) {
        return ResponseEntity.ok(foodItemService.getFoodItemsByRestaurant(restaurantId));
    }
}
