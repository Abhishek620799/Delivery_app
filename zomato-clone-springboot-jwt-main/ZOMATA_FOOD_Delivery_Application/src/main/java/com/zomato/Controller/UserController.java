package com.zomato.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zomato.DTO.User.LoginRequest;
import com.zomato.DTO.User.LoginResponseDto;
import com.zomato.DTO.User.SignupUserRequestDto;
import com.zomato.DTO.User.UpdateUsersRequestDto;
import com.zomato.DTO.User.UserPasswordUpdateRequest;
import com.zomato.Entity.User;
import com.zomato.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;

	@PostMapping("/signup")
	public ResponseEntity<String> signupUser(@RequestBody SignupUserRequestDto signupReq) {
		userService.signupUser(signupReq);
		return ResponseEntity.ok("User Register Successfully!");

	}
	
	@PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequest request) {
        LoginResponseDto login = userService.login(request);
        return ResponseEntity.ok(login);
    }
	
	 @PutMapping("/update") 
	    public ResponseEntity<String> updateUser(@RequestBody UpdateUsersRequestDto request) {
	        userService.updateUser(request); 
	        return ResponseEntity.ok("User updated successfully");
	    }

	    @DeleteMapping("/delete")
	    public ResponseEntity<String> deleteUser() {
	        userService.deleteUser();
	        return ResponseEntity.ok("User deleted successfully");
	    }
	    
	    @PutMapping("/updatePassword")
	    public ResponseEntity<String> updatePassword(@RequestBody UserPasswordUpdateRequest userPassUpdateReq) {
	    	userService.updatePassword(userPassUpdateReq);
			return ResponseEntity.ok("Password updated successfully!");
	    } 
	    
	    @DeleteMapping("/soft-delete")
	    public ResponseEntity<String> softDeleteUser() {
	        userService.softDeleteUser();
	        return ResponseEntity.ok("User soft-deleted successfully");
	    }

	    @GetMapping("/all")
	    public ResponseEntity<List<User>> getAllActiveUsers() {
	        List<User> users = userService.getAllActiveUsers();
	        return ResponseEntity.ok(users);
	    }
}
