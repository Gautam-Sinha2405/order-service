package com.training.demo.exception;

import org.springframework.http.HttpStatus;

public class ApiException extends RuntimeException {
	
	private final HttpStatus status;
    private final String errorCode;

    public ApiException(
            HttpStatus status,
            String errorCode,
            String message) {

        super(message);
        this.status = status;
        this.errorCode = errorCode;
    }

    public ApiException(ErrorCode errorCode, String message) {
        this(errorCode.getStatus(), errorCode.name(), message);
    }

    public static ApiException notFound(
            ErrorCode errorCode,
            String entity,
            Long id) {

        return new ApiException(
                errorCode,
                entity + " not found with id: " + id);
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getErrorCode() {
        return errorCode;
    }

}
