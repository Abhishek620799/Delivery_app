package com.zomato.DTO.foodItems;

public class FoodItemRequestDto {

	private String name;
	private double price;
	private String description;
	private String restaurantId;

	public FoodItemRequestDto() {
		super();
	} 

	public FoodItemRequestDto(String name, double price, String description, String restaurantId) {
		super();
		this.name = name;
		this.price = price;
		this.description = description;
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(String restaurantId) {
		this.restaurantId = restaurantId;
	}

	@Override
	public String toString() {
		return "FoodItemRequestDto [name=" + name + ", price=" + price + ", description=" + description
				+ ", restaurantId=" + restaurantId + "]";
	}

}
