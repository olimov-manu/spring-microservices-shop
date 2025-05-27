package com.projects.usersservice.commons;

import lombok.Getter;

@Getter
public enum ExceptionMessages {
    ROLE_NOT_FOUND("Нету роли с таким именем!");

    private String message;

    ExceptionMessages(String message) {
        this.message = message;
    }
}
