package com.zomato.DTO.restaurant;

 

public class RestaurantUpdateRequestDto {

	private String name;
	private String address;
	private String contact;

	public RestaurantUpdateRequestDto() {
		super();
	}

	public RestaurantUpdateRequestDto(String name, String address, String contact) {
		super();
		this.name = name;
		this.address = address;
		this.contact = contact;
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

	@Override
	public String toString() {
		return "RestaurantUpdateRequestDto [name=" + name + ", address=" + address + ", contact=" + contact + "]";
	}

}
