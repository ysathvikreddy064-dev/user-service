package com.javaexpress.user_service.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.javaexpress.user_service.model.Credential;

public interface CredentialRepository extends JpaRepository<Credential, Integer> {
    Optional<Credential> findByUsername(String username);
}
