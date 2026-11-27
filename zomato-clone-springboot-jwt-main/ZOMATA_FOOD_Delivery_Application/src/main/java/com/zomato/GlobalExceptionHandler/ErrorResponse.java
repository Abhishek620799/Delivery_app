package com.zomato.GlobalExceptionHandler;

import java.time.LocalDateTime;

public class ErrorResponse {
	private LocalDateTime localDateTime;
	private String msg;
	private String details;
	public ErrorResponse(LocalDateTime now, String message, String description) {
		super();
		this.localDateTime =now;
		this.msg = message;
		this.details = description;

	}
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
	public void setLocalDateTime(LocalDateTime localDateTime) {
		this.localDateTime = localDateTime;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	

}
