package com.zomato.DTO.User;

public class UpdateUsersRequestDto {

	private String email;
	private String role;
	private String phoneNumber;

	public UpdateUsersRequestDto() {
		super();
	}

	public UpdateUsersRequestDto(String email, String role, String phoneNumber) {
		super();
		this.email = email; 
		this.role = role;
		this.phoneNumber = phoneNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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
		return "UpdateUsersRequestDto [email=" + email + ", role=" + role + ", phoneNumber=" + phoneNumber + "]";
	}

}
