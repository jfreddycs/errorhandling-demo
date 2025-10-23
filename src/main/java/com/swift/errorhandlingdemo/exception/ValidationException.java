package com.swift.errorhandlingdemo.exception;

import com.swift.errorhandlingdemo.enums.ErrorCode;
import org.springframework.dao.DataIntegrityViolationException;

public class ValidationException extends BusinessException {
    public ValidationException(ErrorCode errorCode, String dataIntegrityViolation, DataIntegrityViolationException e) {
        super(errorCode);
    }

    public ValidationException(ErrorCode errorCode, String details) {
        super(errorCode, details);
    }
}







