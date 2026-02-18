package com.example.base_setup.repository;

import com.example.base_setup.dto.user.UserResponseDto;
import com.example.base_setup.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User,String> {
    @Query("{ 'email': ?0, 'isActive': true }")
    Optional<User> findByEmail(String email);

    @Query(value = "{ 'email': ?0, 'isActive': true }", exists = true)
    boolean existsByEmail(String email);

    List<User> findByIsActiveTrue();

}
