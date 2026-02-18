package com.example.base_setup.controller;

import com.example.base_setup.dto.LoginRequestDto;
import com.example.base_setup.dto.LoginResponseDto;
import com.example.base_setup.dto.user.UserRegisterRequestDto;
import com.example.base_setup.exception.ApplicationException;
import com.example.base_setup.model.User;
import com.example.base_setup.serviceimpl.AuthenticationServiceImpl;
import com.example.base_setup.serviceimpl.JwtServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthenticationController {
    private final JwtServiceImpl jwtService;
    private final AuthenticationServiceImpl authenticationService;

    @PostMapping("/signup")
    public ResponseEntity<String> register(@RequestBody UserRegisterRequestDto userRegisterRequestDto) throws ApplicationException {
        return ResponseEntity.ok(authenticationService.signup(userRegisterRequestDto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> authenticate(@RequestBody LoginRequestDto loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);
        LoginResponseDto loginResponse = new LoginResponseDto();
        loginResponse.setToken(jwtService.generateToken(authenticatedUser));
        loginResponse.setExpireIn(jwtService.getExpirationTime());
        return ResponseEntity.ok(loginResponse);
    }
}
