package com.projects.usersservice.services;

import com.projects.usersservice.commons.ExceptionMessages;
import com.projects.usersservice.controllers.requests.RegisterUserReq;
import com.projects.usersservice.controllers.responses.JwtRes;
import com.projects.usersservice.entities.Role;
import com.projects.usersservice.entities.User;
import com.projects.usersservice.exceptions.RecordNotFoundEx;
import com.projects.usersservice.repos.RoleRepo;
import com.projects.usersservice.repos.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepo userRepo, RoleRepo roleRepo, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    public JwtRes register(RegisterUserReq registerUserReq) {
        Role role = roleRepo.findById(registerUserReq.roleId()).orElseThrow(
                () -> new RecordNotFoundEx(ExceptionMessages.ROLE_NOT_FOUND.getMessage())
        );

        User savedUser = userRepo.save(
                User
                    .builder()
                    .firstName(registerUserReq.firstName())
                    .name(registerUserReq.name())
                    .surname(registerUserReq.surname())
                    .email(registerUserReq.email())
                    .password(passwordEncoder.encode(registerUserReq.password()))
                    .role(role)
                    .build()
        );

        String jwtToken = jwtService.generateToken(registerUserReq.email(), Map.of());
        return JwtRes
                .builder()
                .userId(savedUser.getId())
                .token(jwtToken)
                .build();
    }
}
