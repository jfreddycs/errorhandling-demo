package com.swift.errorhandlingdemo.exception;

import com.swift.errorhandlingdemo.enums.ErrorCode;

public class DataAccessException extends BusinessException {
    public DataAccessException(ErrorCode errorCode) {
        super(errorCode);
    }

    public DataAccessException(ErrorCode errorCode, String details) {
        super(errorCode, details);
    }

    public DataAccessException(ErrorCode errorCode, String details, Throwable cause) {
        super(errorCode, details, cause);
    }
}