package com.zomato.Entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("food_items")
public class FoodItem {
	@Id
	private String id;
	private String name;
	private double price;
	private String description;
	private String restaurantId; 
	private boolean deleted = false;

	public FoodItem() { 
		super();
	}
 
	public FoodItem(String id, String name, double price, String description, String restaurantId, boolean deleted) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.description = description;
		this.restaurantId = restaurantId;
		this.deleted = deleted;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public boolean isDeleted() {
		return deleted;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}

	@Override
	public String toString() {
		return "FoodItem [id=" + id + ", name=" + name + ", price=" + price + ", description=" + description
				+ ", restaurantId=" + restaurantId + ", deleted=" + deleted + "]";
	}

}
