package com.zomato.DAO;

import java.util.List;
import java.util.Optional;

import com.zomato.Entity.User;

public interface IUserDao {

	Optional<User> findByUserName(String username);

	boolean existsByUserName(String username);

	boolean existsByEmail(String email);

	void saveUser(User user);

	void deleteByUserName(String username);

	List<User> findAllUsers();

	void softDeleteByUserName(String username);

}
