package com.projects.usersservice.controllers.responses;

import lombok.Builder;

@Builder
public record UserCreatedRes(
        Long userId,
        String token
) {}
