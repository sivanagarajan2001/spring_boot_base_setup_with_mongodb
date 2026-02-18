package com.example.base_setup.service;

import com.example.base_setup.dto.user.UserResponseDto;
import com.example.base_setup.model.User;

import java.util.List;

public interface UserService {
    UserResponseDto mapToDto(User user);
    List<UserResponseDto> allUsers();
}
