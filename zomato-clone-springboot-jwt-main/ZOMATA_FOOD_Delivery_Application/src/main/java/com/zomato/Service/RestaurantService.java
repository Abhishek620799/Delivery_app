package com.zomato.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zomato.DAO.IRestaurantDao;
import com.zomato.DTO.restaurant.RestaurantRequestDto;
import com.zomato.DTO.restaurant.RestaurantResponseDto;
import com.zomato.DTO.restaurant.RestaurantUpdateRequestDto;
import com.zomato.DTO.restaurant.RestaurantWithFoodsResponseDto;
import com.zomato.Entity.FoodItem;
import com.zomato.Entity.Restaurant;
import com.zomato.GlobalExceptionHandler.UserException;

@Service
public class RestaurantService {

    @Autowired
    private IRestaurantDao restaurantDao;

    @Autowired
    private FoodItemService foodItemService;

    public void addRestaurant(RestaurantRequestDto dto) {
        if (restaurantDao.existsByName(dto.getName())) {
            throw new UserException("Restaurant with this name already exists");
        }

        Restaurant restaurant = new Restaurant();
        restaurant.setName(dto.getName());
        restaurant.setAddress(dto.getAddress());
        restaurant.setContact(dto.getContact());
        restaurantDao.save(restaurant);
    }

    public void updateRestaurant(RestaurantUpdateRequestDto dto) {
        Optional<Restaurant> existingOpt = restaurantDao.findByName(dto.getName());
        if (!existingOpt.isPresent()) {
            throw new UserException("Restaurant not found");
        }

        Restaurant existing = existingOpt.get();
        if (existing.isDeleted()) {
            throw new UserException("Restaurant is soft deleted");
        }

        existing.setAddress(dto.getAddress());
        existing.setContact(dto.getContact());

        restaurantDao.save(existing);
    }

    public void softDeleteRestaurant(String name) {
        Optional<Restaurant> restaurantOpt = restaurantDao.findByName(name);
        if (!restaurantOpt.isPresent()) {
            throw new UserException("Restaurant not found");
        }

        Restaurant restaurant = restaurantOpt.get();
        if (restaurant.isDeleted()) {
            throw new UserException("Restaurant already soft deleted");
        }

        restaurant.setDeleted(true);
        restaurantDao.save(restaurant);
    }

    public void hardDeleteRestaurant(String name) {
        Optional<Restaurant> restaurantOpt = restaurantDao.findByName(name);
        if (!restaurantOpt.isPresent()) {
            throw new UserException("Restaurant not found");
        }

        restaurantDao.deleteByName(name);
    }

    public List<RestaurantResponseDto> getAllActiveRestaurants() {
        return restaurantDao.findAll().stream().filter(r -> !r.isDeleted())
                .map(r -> new RestaurantResponseDto(r.getName(), r.getAddress(), r.getContact(), r.isDeleted()))
                .collect(Collectors.toList());
    }

    public RestaurantWithFoodsResponseDto getRestaurantWithFood(String name) {
        Restaurant restaurant = restaurantDao.findByName(name)
                .orElseThrow(() -> new UserException("Restaurant not found"));

        if (restaurant.isDeleted()) {
            throw new UserException("Restaurant is soft deleted");
        }

        List<FoodItem> foodItems = foodItemService.getFoodItemsByRestaurant(restaurant.getId());

        return new RestaurantWithFoodsResponseDto(
                restaurant.getName(),
                restaurant.getAddress(),
                restaurant.getContact(),
                foodItems
        );
    }

    public String getRestaurantIdByName(String name) {
        Restaurant restaurant = restaurantDao.findByName(name)
                .orElseThrow(() -> new UserException("Restaurant not found"));
        return restaurant.getId();
    }
}
