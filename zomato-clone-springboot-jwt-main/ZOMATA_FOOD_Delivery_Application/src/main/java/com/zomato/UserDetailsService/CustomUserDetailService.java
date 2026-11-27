package com.zomato.UserDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.zomato.DAO.IUserDao;
import com.zomato.Entity.User;

@Component
public class CustomUserDetailService implements UserDetailsService {
	
	@Autowired
	private IUserDao userdao; 

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// Username parameter is raw, UserEntity stores raw username
		User userEntity = userdao.findByUserName(username)
	            .orElseThrow(() -> new UsernameNotFoundException("User Not Found: " + username));
		// CustomUserDetails.build will handle the raw role from Entity
		return CustomUserDetails.build(userEntity);
	}  
}    