package com.zomato.DTO.User;

public class UserPasswordUpdateRequest {

	private String oldPass;
	private String newPass;

	public UserPasswordUpdateRequest() {
		super();
	}

	public UserPasswordUpdateRequest(String oldPass, String newPass) {
		super();
		this.oldPass = oldPass;
		this.newPass = newPass;
	}

	public String getOldPass() {
		return oldPass;
	}

	public void setOldPass(String oldPass) {
		this.oldPass = oldPass;
	}

	public String getNewPass() {
		return newPass;
	}

	public void setNewPass(String newPass) {
		this.newPass = newPass;
	}

	@Override
	public String toString() {
		return "UserPasswordUpdateRequest [oldPass=" + oldPass + ", newPass=" + newPass + "]";
	}

}
