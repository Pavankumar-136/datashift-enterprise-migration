package com.datashift.connection.dto;

public class ConnectionValidationResult {

    private final boolean valid;
    private final String message;

    public ConnectionValidationResult(boolean valid, String message) {
        this.valid = valid;
        this.message = message;
    }

    public boolean isValid() {
        return valid;
    }

    public String getMessage() {
        return message;
    }
}