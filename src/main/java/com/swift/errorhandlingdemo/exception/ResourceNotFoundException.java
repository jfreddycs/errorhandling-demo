package com.swift.errorhandlingdemo.exception;

import com.swift.errorhandlingdemo.enums.ErrorCode;

public class ResourceNotFoundException extends BusinessException {
    public ResourceNotFoundException(ErrorCode errorCode) {
        super(errorCode);
    }

    public ResourceNotFoundException(ErrorCode errorCode, String details) {
        super(errorCode, details);
    }
}
