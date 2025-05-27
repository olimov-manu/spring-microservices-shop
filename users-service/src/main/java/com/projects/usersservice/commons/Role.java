package com.projects.usersservice.commons;

import lombok.Getter;

@Getter
public enum Role {
    ADMIN("ADMIN"),
    MANAGER("MANAGER"),
    USER("USER");

    private final String role;

    Role(String role) {
        this.role = role;
    }
}
