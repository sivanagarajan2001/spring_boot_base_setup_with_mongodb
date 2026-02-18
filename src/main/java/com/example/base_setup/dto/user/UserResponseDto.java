package com.example.base_setup.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
    private boolean isActive;
}
