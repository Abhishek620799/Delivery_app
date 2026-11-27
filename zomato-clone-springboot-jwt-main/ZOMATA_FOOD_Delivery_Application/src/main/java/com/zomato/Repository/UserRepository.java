package com.zomato.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.zomato.Entity.User;

public interface UserRepository extends MongoRepository<User, String> {

	Optional<User> findByUserName(String username);
    boolean existsByUserName(String username);
    boolean existsByEmail(String email);
    void deleteByUserName(String username);
    List<User> findAll();
}
