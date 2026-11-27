package com.zomato.Validations;

import org.springframework.stereotype.Component;

import com.zomato.GlobalExceptionHandler.UserException;

@Component
public class EmailValidation {
	public boolean validateEmail(String email)
	{
		String regex="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
		if(email==null || !email.matches(regex))
		{
			throw new UserException("Invalid email");
		}
		return true;
	}

}
