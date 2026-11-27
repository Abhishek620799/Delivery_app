package com.zomato.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zomato.Entity.Restaurant;
import com.zomato.GlobalExceptionHandler.UserException;
import com.zomato.Repository.RestaurantRepository;

@Component
public class RestaurantDaoImpl implements IRestaurantDao {

    @Autowired
    private RestaurantRepository restaurantRepo;

    @Override
    public Optional<Restaurant> findByName(String name) {
        return restaurantRepo.findByName(name);
    }

    @Override
    public boolean existsByName(String name) {
        return restaurantRepo.existsByName(name);
    }

    @Override
    public void save(Restaurant restaurant) {
        restaurantRepo.save(restaurant);
    }

    @Override
    public void deleteByName(String name) {
        Restaurant restaurant = restaurantRepo.findByName(name)
                .orElseThrow(() -> new UserException("Restaurant not found with name: " + name));
        restaurantRepo.delete(restaurant);
    }



    @Override
    public List<Restaurant> findAll() {
        return restaurantRepo.findAll();
    }

    @Override
    public void softDeleteByName(String name) {
        Optional<Restaurant> restaurantOpt = restaurantRepo.findByName(name);
        restaurantOpt.ifPresent(restaurant -> {
            restaurant.setDeleted(true);
            restaurantRepo.save(restaurant);
        });
    }
}
