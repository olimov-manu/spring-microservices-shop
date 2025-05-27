package com.projects.usersservice.controllers.responses;

import lombok.Builder;

@Builder
public record JwtRes(
        Long userId,
        String token
) {}
