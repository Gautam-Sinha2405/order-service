package com.training.demo.exception;

import org.springframework.http.HttpStatus;

import com.training.demo.entity.SagaStep;

import lombok.Getter;

@Getter
public class OrderProcessingException extends ApiException {
	
	 private final Long orderId;

	    public OrderProcessingException(
	            Long orderId,
	            SagaStep failedStep,
	            HttpStatus status,
	            String errorCode,
	            String message) {

	        super(
	                status,
	                errorCode,
	                "Order %d failed at %s: %s"
	                        .formatted(orderId, failedStep, message)
	        );

	        this.orderId = orderId;
	    }

}
