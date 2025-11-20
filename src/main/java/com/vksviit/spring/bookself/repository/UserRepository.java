package com.vksviit.spring.bookself.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.vksviit.spring.bookself.models.User;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}