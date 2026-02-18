package com.example.base_setup.controller;

import com.example.base_setup.dto.user.UserResponseDto;
import com.example.base_setup.model.User;
import com.example.base_setup.service.UserService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = (User) authentication.getPrincipal();
        UserResponseDto currentUserResponse=userService.mapToDto(currentUser);
        return ResponseEntity.ok(currentUserResponse);
    }

    @GetMapping("/")
    public ResponseEntity<List<UserResponseDto>> allUsers() {
        List<UserResponseDto> users = userService.allUsers();
        return ResponseEntity.ok(users);
    }
}
