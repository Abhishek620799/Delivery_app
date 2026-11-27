package com.zomato.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zomato.DTO.restaurant.RestaurantRequestDto;
import com.zomato.DTO.restaurant.RestaurantResponseDto;
import com.zomato.DTO.restaurant.RestaurantUpdateRequestDto;
import com.zomato.DTO.restaurant.RestaurantWithFoodsResponseDto;
import com.zomato.Service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @PostMapping("/addRestro")
    public ResponseEntity<String> addRestaurant(@RequestBody RestaurantRequestDto dto) {
        restaurantService.addRestaurant(dto);
        return new ResponseEntity<>("Restaurant added successfully", HttpStatus.CREATED);
    }

    @PutMapping("/updateRestro")
    public ResponseEntity<String> updateRestaurant(@RequestBody RestaurantUpdateRequestDto dto) {
        restaurantService.updateRestaurant(dto);
        return new ResponseEntity<>("Restaurant updated successfully", HttpStatus.OK);
    }

    @DeleteMapping("/softDelete/{name}")
    public ResponseEntity<String> softDelete(@PathVariable String name) {
        restaurantService.softDeleteRestaurant(name);
        return new ResponseEntity<>("Restaurant soft deleted", HttpStatus.OK);
    }

    @DeleteMapping("/hardDelete/{name}")
    public ResponseEntity<String> hardDelete(@PathVariable String name) {
        restaurantService.hardDeleteRestaurant(name);
        return new ResponseEntity<>("Restaurant hard deleted", HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RestaurantResponseDto>> getAllActiveRestaurants() {
        return new ResponseEntity<>(restaurantService.getAllActiveRestaurants(), HttpStatus.OK);
    } 

    @GetMapping("/with-food/{name}")
    public ResponseEntity<RestaurantWithFoodsResponseDto> getRestaurantWithFood(@PathVariable String name) {
        return ResponseEntity.ok(restaurantService.getRestaurantWithFood(name));
    }

    @GetMapping("/id-by-name/{name}") 
    public ResponseEntity<String> getRestaurantIdByName(@PathVariable String name) {
        return ResponseEntity.ok(restaurantService.getRestaurantIdByName(name));
    }
}
