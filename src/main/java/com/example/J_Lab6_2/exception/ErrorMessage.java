package com.example.J_Lab6_2.exception;

import lombok.Data;
import java.time.ZonedDateTime;

@Data
public class ErrorMessage {
    private ZonedDateTime timestamp;
    private int status;
    private String error;
    private String path;

    public ErrorMessage(int status, String error, String path) {
        this.timestamp = ZonedDateTime.now();
        this.status = status;
        this.error = error;
        this.path = path;
    }
}
