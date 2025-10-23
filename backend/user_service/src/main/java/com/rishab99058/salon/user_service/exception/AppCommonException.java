package com.rishab99058.salon.user_service.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

public class AppCommonException extends RuntimeException {
    private String message;
    public AppCommonException(String message) {
        super(message);
    }
}
