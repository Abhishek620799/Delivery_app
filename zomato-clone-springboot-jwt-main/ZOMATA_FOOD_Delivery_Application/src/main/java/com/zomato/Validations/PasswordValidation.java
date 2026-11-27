package com.zomato.Validations;

import org.springframework.stereotype.Component;

import com.zomato.GlobalExceptionHandler.UserException;

@Component
public class PasswordValidation {
	public boolean validatePassword(String password)
	{
		if(password==null ||password.length()<8)
		{
			throw new UserException("Invalid password");
		}
		
		boolean hasUpper=password.matches(".*[A-Z].*");
		boolean hasLower=password.matches(".*[a-z].*");
		boolean hasDigit=password.matches(".*\\d.*");
		boolean hasSpecialChar=password.matches(".*[@$!%*?&].*");
		
		if(!hasUpper || !hasLower || !hasDigit || !hasSpecialChar)
		{ 
			return false;
		}
		return true;
	}


}
