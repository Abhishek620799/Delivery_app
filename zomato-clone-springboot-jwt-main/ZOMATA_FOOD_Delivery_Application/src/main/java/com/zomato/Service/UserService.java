package com.zomato.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.zomato.DAO.IUserDao;
import com.zomato.DTO.User.LoginRequest;
import com.zomato.DTO.User.LoginResponseDto;
import com.zomato.DTO.User.SignupUserRequestDto;
import com.zomato.DTO.User.UpdateUsersRequestDto;
import com.zomato.DTO.User.UserPasswordUpdateRequest;
import com.zomato.Entity.User;
import com.zomato.GlobalExceptionHandler.UserException;
import com.zomato.JwtUtil.JwtUtil;
import com.zomato.UserDetailsService.CustomUserDetails;
import com.zomato.Validations.EmailValidation;
import com.zomato.Validations.PasswordValidation;
import com.zomato.Validations.UsernameValidation;

@Service
public class UserService {

    @Autowired
    private IUserDao dao;

    @Autowired
    private UsernameValidation usernameValidation;

    @Autowired
    private PasswordValidation passwordValidation;

    @Autowired
    private EmailValidation emailValidation;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public void signupUser(SignupUserRequestDto request) {
        usernameValidation.validateUsername(request.getUserName());
        emailValidation.validateEmail(request.getEmail());
        passwordValidation.validatePassword(request.getPassword());

        if (dao.existsByUserName(request.getUserName())) {
            throw new UserException("Username already exists");
        }
        if (dao.existsByEmail(request.getEmail())) {
            throw new UserException("Email already exists");
        }

        User user = new User();
        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setPhoneNumber(request.getPhoneNumber());

        dao.saveUser(user);
    }

    public LoginResponseDto login(LoginRequest loginReq) {
        User foundUser = dao.findByUserName(loginReq.getUserName())
                .orElseThrow(() -> new UserException("User Not Found"));

        // Use passwordEncoder.matches() instead of direct equals
        if (!passwordEncoder.matches(loginReq.getPassword(), foundUser.getPassword())) {
            throw new UserException("Invalid User name or password");
        }
 
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginReq.getUserName(), loginReq.getPassword()));
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String role = userDetails.getAuthorities().stream().findFirst().map(GrantedAuthority::getAuthority)
                .orElseThrow(() -> new UserException("User has no role assigned"));

        String token = jwtService.generateToken(userDetails	.getUsername(), role);

        LoginResponseDto loginResponse = new LoginResponseDto(foundUser.getUserName(), foundUser.getEmail(),
                foundUser.getRole(), token);
        return loginResponse;
    } 
  
    public void updateUser(UpdateUsersRequestDto request) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if (currentUsername == null) {
            throw new UserException("User not authenticated");
        }

        Optional<User> currentUser = dao.findByUserName(currentUsername);

        if (currentUser.isEmpty()) {
            throw new UserException("User not found: " + currentUsername);
        }

        User user = currentUser.get();

        if (request.getEmail() != null && !request.getEmail().isEmpty()) {
            emailValidation.validateEmail(request.getEmail());
            user.setEmail(request.getEmail());
        }

        if (request.getRole() != null && !request.getRole().isEmpty()) {
            user.setRole(request.getRole());
        }

        if (request.getPhoneNumber() != null && !request.getPhoneNumber().isEmpty()) {
            user.setPhoneNumber(request.getPhoneNumber()); // <-- fixed here
        }

        dao.saveUser(user);
    }

    public void deleteUser() {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if (currentUsername == null) {
            throw new UserException("User not authenticated");
        }

        Optional<User> existing = dao.findByUserName(currentUsername);
        if (existing.isEmpty()) {
            throw new UserException("User not found: " + currentUsername);
        }
        dao.deleteByUserName(currentUsername);
    }

    public void updatePassword(UserPasswordUpdateRequest userPassUpdateReq) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if (currentUsername == null) {
            throw new UserException("User not authenticated");
        }

        Optional<User> userOptional = dao.findByUserName(currentUsername);
        if (userOptional.isEmpty()) {
            throw new UserException("User not found: " + currentUsername);
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(userPassUpdateReq.getOldPass(), user.getPassword())) {
            throw new UserException("Incorrect old password.");
        }

        passwordValidation.validatePassword(userPassUpdateReq.getNewPass());
        user.setPassword(passwordEncoder.encode(userPassUpdateReq.getNewPass()));
        dao.saveUser(user);
    }

    // Soft delete the currently authenticated user
    public void softDeleteUser() {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if (currentUsername == null) {
            throw new UserException("User not authenticated");
        }

        Optional<User> existing = dao.findByUserName(currentUsername);
        if (existing.isEmpty()) {
            throw new UserException("User not found: " + currentUsername);
        }

        dao.softDeleteByUserName(currentUsername);  // Call the DAO method for soft delete
    }

    // Get all users who are not soft-deleted
    public List<User> getAllActiveUsers() {
        List<User> allUsers = dao.findAllUsers();
        return allUsers.stream()
                .filter(user -> !Boolean.TRUE.equals(user.isDeleted()))
                .toList();
    }
}
