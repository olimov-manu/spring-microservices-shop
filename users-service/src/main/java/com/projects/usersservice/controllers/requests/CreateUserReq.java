package com.projects.usersservice.controllers.requests;

import jakarta.validation.constraints.NotBlank;

public record CreateUserReq(
        @NotBlank String firstName,
        @NotBlank String name,        
        @NotBlank String surname,        
        @NotBlank String email,        
        @NotBlank String password
){}
