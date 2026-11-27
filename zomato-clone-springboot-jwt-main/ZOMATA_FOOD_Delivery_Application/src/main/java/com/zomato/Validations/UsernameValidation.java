package com.zomato.Validations;

import org.springframework.stereotype.Component;

import com.zomato.GlobalExceptionHandler.UserException;

@Component
public class UsernameValidation {
public boolean validateUsername(String username) {
		
		if(username==null || username.isBlank())
		{
			throw new UserException("Username can't be empty");
		}
		if (!username.matches("^[a-zA-Z0-9._-]{4,}$")) {
		    throw new UserException("Username must be at least 4 characters and contain only letters, numbers, '.', '_', or '-'");
		}

		return true;
		
	}


}
