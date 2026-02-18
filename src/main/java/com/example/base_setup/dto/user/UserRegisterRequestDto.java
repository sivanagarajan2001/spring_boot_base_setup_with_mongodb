package com.example.base_setup.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterRequestDto {
    private String firstName;
    private String lastName;
    private String password;
    private String email;

}
