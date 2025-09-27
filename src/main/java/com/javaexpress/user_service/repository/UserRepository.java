package com.javaexpress.user_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaexpress.user_service.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{

    Optional<User> findByCredential_Username(String username);

}
