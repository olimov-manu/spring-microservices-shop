package com.projects.usersservice.exceptions;

import com.projects.usersservice.exceptions.responses.BasicErrorRes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({RecordNotFoundEx.class})
    public ResponseEntity<BasicErrorRes> handleRecordNotFound(RecordNotFoundEx ex){
        return ResponseEntity.status(404).body(
                BasicErrorRes.builder().message(ex.getMessage()).build()
        );
    }
}
