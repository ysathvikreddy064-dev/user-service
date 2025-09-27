package com.javaexpress.user_service.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.javaexpress.user_service.Helper.UserMappingHelper;
import com.javaexpress.user_service.dto.UserDto;
import com.javaexpress.user_service.model.Credential;
import com.javaexpress.user_service.model.User;
import com.javaexpress.user_service.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional 
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDto save(UserDto userDto) {
        User user = UserMappingHelper.map(userDto);
        User saved = userRepository.save(user);
        return UserMappingHelper.map(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto findById(Integer userId) {
        return userRepository.findById(userId)
            .map(UserMappingHelper::map)
            .orElseThrow(() -> new RuntimeException("User not found in DB: " + userId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> findAll() {
        return userRepository.findAll().stream()
            .sorted(Comparator.comparing(User::getUserId)) 
            .map(UserMappingHelper::map)
            .collect(Collectors.toList()); 
    }

    @Override
    public UserDto update(Integer userId, UserDto userDto) {
        // Load existing entity
        User existing = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found in DB: " + userId));

        // ---- Partial update (copy only non-null fields from DTO) ----
        if (userDto.getFirstName() != null) existing.setFirstName(userDto.getFirstName());
        if (userDto.getLastName()  != null) existing.setLastName(userDto.getLastName());
        if (userDto.getEmail()     != null) existing.setEmail(userDto.getEmail());
        if (userDto.getPhone()     != null) existing.setPhone(userDto.getPhone());

        // Nested: Credential (create if absent, then copy fields)
        if (userDto.getCredentialDto() != null) {
            var cdto = userDto.getCredentialDto();

            Credential cred = existing.getCredential();
            if (cred == null) {
                cred = new Credential();
                cred.setUser(existing);     // maintain both sides if bidirectional
                existing.setCredential(cred);
            }
            if (cdto.getUsername() != null) cred.setUsername(cdto.getUsername());
            if (cdto.getPassword() != null) {
                cred.setPassword(cdto.getPassword());
            }
            // copy other credential flags if present (enabled, locked, etc.)
        }

        // Persist and return
        User updated = userRepository.save(existing);
        return UserMappingHelper.map(updated);
    }

    @Override
    public void deleteById(Integer userId) {
        userRepository.deleteById(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto findByUsername(String username) {
        User user = userRepository.findByCredential_Username(username)
        .orElseThrow(() -> new RuntimeException("User not found for username: " + username));
        return UserMappingHelper.map(user);
    }
}
