package com.javaexpress.user_service.service;

import java.util.List;

import com.javaexpress.user_service.dto.UserDto;

public interface UserService {

    UserDto save(UserDto userDto);
    UserDto findById(Integer userdId);
    List<UserDto> findAll();
    UserDto update(Integer userId, UserDto userDto);
    void deleteById(Integer userId);
    UserDto findByUsername(String username);
    
}
