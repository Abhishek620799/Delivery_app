package com.zomato.DTO.restaurant;

import java.util.List;

import com.zomato.Entity.FoodItem;

public class RestaurantResponseDto {

	private String name;
	private String address;
	private String contact;
	private boolean deleted = false; // for soft delete

	public RestaurantResponseDto() {
		super();
	}

	public RestaurantResponseDto(String name, String address, String contact, boolean deleted) {
		super();
		this.name = name;
		this.address = address;
		this.contact = contact;
		this.deleted = deleted;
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

	public boolean isDeleted() {
		return deleted;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}

	@Override
	public String toString() {
		return "RestaurantResponseDto [name=" + name + ", address=" + address + ", contact=" + contact + ", deleted="
				+ deleted + "]";
	}

}
