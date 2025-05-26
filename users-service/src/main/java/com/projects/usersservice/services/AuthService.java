package com.projects.usersservice.services;

import com.projects.usersservice.controllers.requests.CreateUserReq;
import com.projects.usersservice.controllers.responses.UserCreatedRes;
import com.projects.usersservice.entities.User;
import com.projects.usersservice.repos.UserRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {
    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepo userRepo, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }
    
    public UserCreatedRes authenticate(CreateUserReq createUserRequest) {
        User savedUser = userRepo.save(
                User
                        .builder()
                        .firstName(createUserRequest.firstName())
                        .name(createUserRequest.name())
                        .surname(createUserRequest.surname())
                        .email(createUserRequest.email())
                        .password(passwordEncoder.encode(createUserRequest.password()))
                        .build()
        );


        String jwtToken = jwtService.generateToken(
                createUserRequest.email(),
                Map.of()
        );
        return UserCreatedRes
                .builder()
                .userId(savedUser.getId())
                .token(jwtToken)
                .build();
    }
}
