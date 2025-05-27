package com.projects.usersservice.exceptions;

public class RecordNotFoundEx extends RuntimeException {
    public RecordNotFoundEx(String message) {
        super(message);
    }
}
