package com.projects.usersservice.controllers;

import com.projects.usersservice.controllers.requests.CreateUserReq;
import com.projects.usersservice.controllers.responses.UserCreatedRes;
import com.projects.usersservice.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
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

    @PostMapping("/authenticate")
    public ResponseEntity<UserCreatedRes> authenticate(@Valid @RequestBody CreateUserReq createUserReq){
        return ResponseEntity.ok(authService.authenticate(createUserReq));
    }
}
