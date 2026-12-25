package com.training.demo.client;

import lombok.Getter;

@Getter
public class RemoteServiceException extends RuntimeException{
	
	private final String service;
    private final String operation;
    private final int httpStatus;
    private final String errorCode;

    public RemoteServiceException(
            String service,
            String operation,
            int httpStatus,
            String errorCode,
            String message) {

        super("%s.%s failed: %s".formatted(service, operation, message));

        this.service = service;
        this.operation = operation;
        this.httpStatus = httpStatus;
        this.errorCode = errorCode;
    }

    public boolean isClientError() {
        return httpStatus >= 400 && httpStatus < 500;
    }

    public boolean isUnavailable() {
        return httpStatus == 0;
    }

}
