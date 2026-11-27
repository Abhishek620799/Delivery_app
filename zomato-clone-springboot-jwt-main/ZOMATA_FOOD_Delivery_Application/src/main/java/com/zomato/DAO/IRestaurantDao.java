package com.zomato.DAO;

import java.util.List;
import java.util.Optional;

import com.zomato.Entity.Restaurant;

public interface IRestaurantDao {

	Optional<Restaurant> findByName(String name);

	boolean existsByName(String name);

	void save(Restaurant restaurant);

	void deleteByName(String name);

	List<Restaurant> findAll();

	void softDeleteByName(String name);

}
