package com.ex03.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(OtpRequiredException.class)
    public Map<String, Object> handleOtpRequired(OtpRequiredException ex) {
        return Map.of(
                "timestamp", LocalDateTime.now(),
                "status", HttpStatus.BAD_REQUEST.value(),
                "error", "OTP_REQUIRED",
                "message", ex.getMessage()
        );
    }

    @ExceptionHandler(InvalidOtpException.class)
    public Map<String, Object> handleInvalidOtp(InvalidOtpException ex) {
        return Map.of(
                "timestamp", LocalDateTime.now(),
                "status", HttpStatus.UNAUTHORIZED.value(),
                "error", "INVALID_OTP",
                "message", ex.getMessage()
        );
    }
}