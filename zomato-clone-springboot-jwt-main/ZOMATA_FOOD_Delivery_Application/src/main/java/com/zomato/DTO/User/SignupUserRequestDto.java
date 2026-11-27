package com.zomato.DTO.User;

import org.springframework.data.mongodb.core.index.Indexed;

public class SignupUserRequestDto {

	@Indexed(unique = true)
	private String userName;
	@Indexed(unique = true)
	private String email;
	private String password;
	private String role;
	private String phoneNumber;

	public SignupUserRequestDto() {
		super();
	} 

	public SignupUserRequestDto(String userName, String email, String password, String role, String phoneNumber) {
		super();
		this.userName = userName;
		this.email = email;
		this.password = password;
		this.role = role; 
		this.phoneNumber = phoneNumber;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	@Override
	public String toString() {
		return "SignupUserRequestDto [userName=" + userName + ", email=" + email + ", password=" + password + ", role="
				+ role + ", phoneNumber=" + phoneNumber + "]";
	}

}
