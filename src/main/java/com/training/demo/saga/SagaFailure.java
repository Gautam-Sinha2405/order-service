package com.training.demo.saga;

import org.springframework.http.HttpStatus;

import com.training.demo.client.RemoteServiceException;
import com.training.demo.exception.ApiException;
import com.training.demo.exception.ErrorCode;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SagaFailure {
	

    private HttpStatus status;

    private String errorCode;

    private String message;

    static SagaFailure from(RuntimeException ex) {

        if (ex instanceof RemoteServiceException remote) {

            if (remote.isClientError()) {
                return new SagaFailure(
                        HttpStatus.UNPROCESSABLE_CONTENT,
                        remote.getErrorCode(),
                        remote.getMessage());
            }

            ErrorCode code = remote.isUnavailable()
                    ? ErrorCode.DOWNSTREAM_UNAVAILABLE
                    : ErrorCode.DOWNSTREAM_ERROR;

            return new SagaFailure(
                    code.getStatus(),
                    code.name(),
                    remote.getMessage());
        }

        if (ex instanceof ApiException api) {
            return new SagaFailure(
                    api.getStatus(),
                    api.getErrorCode(),
                    api.getMessage());
        }

        return new SagaFailure(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ErrorCode.INTERNAL_ERROR.name(),
                "Unexpected error: " + ex.getMessage());
    }

    String reason() {

        String reason = "[" + errorCode + "] " + message;

        return reason.length() <= 500
                ? reason
                : reason.substring(0, 500);
    }
}



