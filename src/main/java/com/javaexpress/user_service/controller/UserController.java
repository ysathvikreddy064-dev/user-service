package com.javaexpress.user_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.javaexpress.user_service.dto.UserDto;
import com.javaexpress.user_service.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/users")
@Slf4j
@RequiredArgsConstructor // constructor injection
public class UserController {

    private final UserService userService;

    // === CREATE ===
    @PostMapping
    public ResponseEntity<UserDto> save(@Valid @RequestBody UserDto userDto) {
        log.info("UserController::save called");
        UserDto dbUser = userService.save(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dbUser);
    }

    // === READ: by ID ===
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> findById(@PathVariable Integer userId) {
        log.info("UserController::fetch user by id {}", userId);
        return ResponseEntity.ok(userService.findById(userId));
    }

    // === READ: all ===
    @GetMapping
    public ResponseEntity<List<UserDto>> findAll() {
        log.info("UserController::fetch all users");
        return ResponseEntity.ok(userService.findAll());
    }

    // === READ: by username ===
    @GetMapping("/by-username/{username}")
    public ResponseEntity<UserDto> findByUsername(@PathVariable String username) {
        log.info("UserController::fetch user by username {}", username);
        return ResponseEntity.ok(userService.findByUsername(username));
    }

    // === UPDATE ===
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> update(@PathVariable Integer userId,
                                          @RequestBody UserDto userDto) {
        log.info("UserController::update user {}", userId);
        return ResponseEntity.ok(userService.update(userId, userDto));
    }

    // === DELETE ===
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete(@PathVariable Integer userId) {
        log.info("UserController::delete user {}", userId);
        userService.deleteById(userId);
        return ResponseEntity.noContent().build();
    }

}

