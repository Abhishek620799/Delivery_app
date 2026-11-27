package com.zomato.Entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("restaurants")
public class Restaurant {

	@Id
	private String id;
	private String name;
	private String address;
	private String contact;
	private boolean deleted = false; // for soft delete

	public Restaurant() {
		super();
	} 

	public Restaurant(String id, String name, String address, String contact, boolean deleted) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.contact = contact;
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
		return "Restaurant [id=" + id + ", name=" + name + ", address=" + address + ", contact=" + contact
				+ ", deleted=" + deleted + "]";
	}

}
