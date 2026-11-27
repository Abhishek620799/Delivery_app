package com.zomato.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.zomato.Entity.User;
import com.zomato.Repository.UserRepository;

@Component
public class UserDaoImpl implements IUserDao {
	@Autowired
	private UserRepository userRepo;

	@Override
	public Optional<User> findByUserName(String username) {

		return userRepo.findByUserName(username);
	}

	@Override
	public boolean existsByUserName(String username) {

		return userRepo.existsByUserName(username);
	}

	@Override
	public boolean existsByEmail(String email) {
		return userRepo.existsByEmail(email);
	}

	@Override
	public void saveUser(User user) {
		userRepo.save(user);
	}

	@Override
	public void deleteByUserName(String username) {
		userRepo.deleteByUserName(username);
	}

	@Override
	public List<User> findAllUsers() {
		return userRepo.findAll();
	}

	@Override
	public void softDeleteByUserName(String username) {
		Optional<User> userOpt = userRepo.findByUserName(username);
		userOpt.ifPresent(user -> {
			user.setDeleted(true);
			userRepo.save(user);
		});
	}

}
