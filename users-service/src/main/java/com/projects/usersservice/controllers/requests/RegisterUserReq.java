package com.projects.usersservice.controllers.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegisterUserReq(
        @NotBlank String firstName,
        @NotBlank String name,        
        @NotBlank String surname,        
        @NotBlank String email,        
        @NotBlank String password,
        @NotNull Long roleId
){}
