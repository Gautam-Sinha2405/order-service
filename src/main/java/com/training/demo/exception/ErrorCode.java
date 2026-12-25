package com.training.demo.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
	 	VALIDATION_FAILED(HttpStatus.BAD_REQUEST),
	    MALFORMED_REQUEST(HttpStatus.BAD_REQUEST),
	    ENDPOINT_NOT_FOUND(HttpStatus.NOT_FOUND),
	    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED),
	    DATA_CONFLICT(HttpStatus.CONFLICT),
	    CONCURRENT_MODIFICATION(HttpStatus.CONFLICT),
	    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR),

	    CUSTOMER_NOT_FOUND(HttpStatus.NOT_FOUND),
	    CUSTOMER_INACTIVE(HttpStatus.UNPROCESSABLE_CONTENT),

	    INSUFFICIENT_BALANCE(HttpStatus.UNPROCESSABLE_CONTENT),
	    INSUFFICIENT_STOCK(HttpStatus.UNPROCESSABLE_CONTENT),
	    PRODUCT_NOT_FOUND(HttpStatus.NOT_FOUND),
	    ORDER_NOT_FOUND(HttpStatus.NOT_FOUND),

	    DOWNSTREAM_REJECTED(HttpStatus.UNPROCESSABLE_CONTENT),
	    DOWNSTREAM_ERROR(HttpStatus.BAD_GATEWAY),
	    DOWNSTREAM_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE);

	    private final HttpStatus status;

	    ErrorCode(HttpStatus status) {
	        this.status = status;
	    }

	    public HttpStatus getStatus() {
	        return this.status;
	    }

}
