package com.example.base_setup.serviceimpl;

import com.example.base_setup.dto.LoginRequestDto;
import com.example.base_setup.dto.user.UserRegisterRequestDto;
import com.example.base_setup.exception.ApplicationException;
import com.example.base_setup.model.User;
import com.example.base_setup.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;


    public String signup(UserRegisterRequestDto userRegisterRequestDto) throws ApplicationException {
        if (userRepository.existsByEmail(userRegisterRequestDto.getEmail()))
            throw new ApplicationException("email id already exists");
        User user = new User();
        user.setUsername(userRegisterRequestDto.getEmail());
        user.setFirstName(userRegisterRequestDto.getFirstName());
        user.setLastName(userRegisterRequestDto.getLastName());
        user.setEmail(userRegisterRequestDto.getEmail());
        user.setActive(true);
        user.setPassword(passwordEncoder.encode(userRegisterRequestDto.getPassword()));
        userRepository.save(user);
        return "Register successful";
    }

    public User authenticate(LoginRequestDto input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getUsername(),
                        input.getPassword()
                )
        );
        return userRepository.findByEmail(input.getUsername())
                .orElseThrow();
    }
}
