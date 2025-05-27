package com.projects.usersservice.exceptions.responses;

import lombok.Builder;

@Builder
public record BasicErrorRes (
        int status,
        String message
){}
