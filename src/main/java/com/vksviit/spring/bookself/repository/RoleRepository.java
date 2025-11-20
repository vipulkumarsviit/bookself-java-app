package com.vksviit.spring.bookself.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.vksviit.spring.bookself.models.ERole;
import com.vksviit.spring.bookself.models.Role;

public interface RoleRepository extends MongoRepository<Role, String> {
    Optional<Role> findByName(ERole name);
}