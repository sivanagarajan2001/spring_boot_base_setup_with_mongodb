package com.example.base_setup.serviceimpl;

import com.example.base_setup.dto.user.UserResponseDto;
import com.example.base_setup.model.User;
import com.example.base_setup.repository.UserRepository;
import com.example.base_setup.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    @Override
    public List<UserResponseDto> allUsers() {
        return userRepository.findByIsActiveTrue()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    public UserResponseDto mapToDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setActive(user.isActive());
        return dto;
    }
}
