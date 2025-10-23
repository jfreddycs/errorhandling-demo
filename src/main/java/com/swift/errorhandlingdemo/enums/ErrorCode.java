package com.swift.errorhandlingdemo.enums;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // Validation Errors: MCS-09-01-01-XXXX
    VALIDATION_ERROR("MCS-09-01-01-0001", "Validation failed"),
    INVALID_EMAIL_FORMAT("MCS-09-01-01-0002", "Invalid email format"),
    INVALID_PHONE_FORMAT("MCS-09-01-01-0003", "Invalid phone number format"),

    // Business Logic Errors: MCS-09-01-02-XXXX
    USER_NOT_FOUND("MCS-09-01-02-0001", "User not found"),
    USER_ALREADY_EXISTS("MCS-09-01-02-0002", "User already exists"),
    INSUFFICIENT_BALANCE("MCS-09-01-02-0003", "Insufficient balance"),

    // Data Access Errors: MCS-09-01-03-XXXX
    DATA_INTEGRITY_VIOLATION("MCS-09-01-03-0001", "Data integrity violation"),
    DATABASE_CONNECTION_ERROR("MCS-09-01-03-0002", "Database connection error"),

    // External Service Errors: MCS-09-01-04-XXXX
    EXTERNAL_SERVICE_UNAVAILABLE("MCS-09-01-04-0001", "External service unavailable"),
    EXTERNAL_SERVICE_TIMEOUT("MCS-09-01-04-0002", "External service timeout"),

    // Security Errors: MCS-09-01-05-XXXX
    UNAUTHORIZED_ACCESS("MCS-09-01-05-0001", "Unauthorized access"),
    INVALID_CREDENTIALS("MCS-09-01-05-0002", "Invalid credentials"),

    // System Errors: MCS-09-01-06-XXXX
    INTERNAL_SERVER_ERROR("MCS-09-01-06-0001", "Internal server error"),
    CONFIGURATION_ERROR("MCS-09-01-06-0002", "Configuration error");

    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }
}