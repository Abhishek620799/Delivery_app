package com.zomato.DTO.restaurant;

import java.util.List;
import com.zomato.Entity.FoodItem;

public class RestaurantWithFoodsResponseDto {
	private String name;
	private String address;
	private String contact;
	private List<FoodItem> foodItems;

	public RestaurantWithFoodsResponseDto() {
	}

	public RestaurantWithFoodsResponseDto(String name, String address, String contact, List<FoodItem> foodItems) {
		this.name = name;
		this.address = address;
		this.contact = contact;
		this.foodItems = foodItems;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public List<FoodItem> getFoodItems() {
		return foodItems;
	}

	public void setFoodItems(List<FoodItem> foodItems) {
		this.foodItems = foodItems;
	}

	@Override
	public String toString() {
		return "RestaurantWithFoodsResponseDto [name=" + name + ", address=" + address + ", contact=" + contact
				+ ", foodItems=" + foodItems + "]";
	}

}
