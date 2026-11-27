package com.zomato.DTO.User;

public class LoginResponseDto {

	private String userName;
	private String email;
	private String role;
	private String token;

	public LoginResponseDto() {
		super();
	}

	public LoginResponseDto(String userName, String email, String role, String token) {
		super();
		this.userName = userName;
		this.email = email;
		this.role = role;
		this.token = token;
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

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	@Override 
	public String toString() {
		return "SignupLoginResponseDto [userName=" + userName + ", email=" + email + ", role=" + role + ", token="
				+ token + "]";
	}

}
