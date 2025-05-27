package com.projects.usersservice.controllers;

import com.projects.usersservice.controllers.requests.RegisterUserReq;
import com.projects.usersservice.controllers.responses.JwtRes;
import com.projects.usersservice.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<JwtRes> register(@Valid @RequestBody RegisterUserReq registerUserReq){
        return ResponseEntity.ok(authService.register(registerUserReq));
    }
}
