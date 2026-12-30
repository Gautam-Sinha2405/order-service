package com.training.demo.exception;


import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.training.demo.client.RemoteServiceException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	  @ExceptionHandler(ApiException.class)
	    public ResponseEntity<ApiError> handleApiException(
	            ApiException ex, HttpServletRequest request) {

	        if (ex.getStatus().is5xxServerError()) {
	            log.error("{} {} failed: {}",
	                    request.getMethod(), request.getRequestURI(),
	                    ex.getMessage(), ex);
	        } else {
	            log.warn("{} {} rejected: [{}] {}",
	                    request.getMethod(), request.getRequestURI(),
	                    ex.getErrorCode(), ex.getMessage());
	        }

	        return build(ex.getStatus(), ex.getErrorCode(),
	                ex.getMessage(), request, null);
	    }

	    @ExceptionHandler(RemoteServiceException.class)
	    public ResponseEntity<ApiError> handleRemoteException(
	            RemoteServiceException ex, HttpServletRequest request) {

	        HttpStatus status = ex.isUnavailable()
	                ? HttpStatus.SERVICE_UNAVAILABLE
	                : ex.isClientError()
	                        ? HttpStatus.UNPROCESSABLE_CONTENT
	                        : HttpStatus.BAD_GATEWAY;

	        return build(status, ex.getErrorCode(),
	                ex.getMessage(), request, null);
	    }

	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ApiError> handleBodyValidation(
	            MethodArgumentNotValidException ex, HttpServletRequest request) {

	        Map<String, String> fieldErrors = new LinkedHashMap<>();

	        ex.getBindingResult().getFieldErrors()
	                .forEach(fe -> fieldErrors.putIfAbsent(
	                        fe.getField(), fe.getDefaultMessage()));

	        ex.getBindingResult().getGlobalErrors()
	                .forEach(ge -> fieldErrors.putIfAbsent(
	                        ge.getObjectName(), ge.getDefaultMessage()));

	        return build(ErrorCode.VALIDATION_FAILED,
	                "Validation failed", request, fieldErrors);
	    }

	    @ExceptionHandler(HandlerMethodValidationException.class)
	    public ResponseEntity<ApiError> handleParameterValidation(
	            HandlerMethodValidationException ex,
	            HttpServletRequest request) {

	        Map<String, String> fieldErrors = new LinkedHashMap<>();

	        ex.getParameterValidationResults().forEach(result ->
	                result.getResolvableErrors().forEach(error ->
	                        fieldErrors.putIfAbsent(
	                                result.getMethodParameter().getParameterName(),
	                                error.getDefaultMessage())));

	        return build(ErrorCode.VALIDATION_FAILED,
	                "Validation failed", request, fieldErrors);
	    }

	    @ExceptionHandler(HttpMessageNotReadableException.class)
	    public ResponseEntity<ApiError> handleUnreadable(
	            HttpMessageNotReadableException ex,
	            HttpServletRequest request) {

	        return build(ErrorCode.MALFORMED_REQUEST,
	                "Request body is missing or is not valid JSON",
	                request, null);
	    }

	    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
	    public ResponseEntity<ApiError> handleTypeMismatch(
	            MethodArgumentTypeMismatchException ex,
	            HttpServletRequest request) {

	        String message = "Invalid value '%s' for parameter '%s'"
	                .formatted(ex.getValue(), ex.getName());

	        return build(ErrorCode.MALFORMED_REQUEST,
	                message, request, null);
	    }

	    @ExceptionHandler(MissingServletRequestParameterException.class)
	    public ResponseEntity<ApiError> handleMissingParam(
	            MissingServletRequestParameterException ex,
	            HttpServletRequest request) {

	        return build(ErrorCode.MALFORMED_REQUEST,
	                "Required parameter '" + ex.getParameterName() + "' is missing",
	                request, null);
	    }

	    @ExceptionHandler(NoResourceFoundException.class)
	    public ResponseEntity<ApiError> handleNoResource(
	            NoResourceFoundException ex,
	            HttpServletRequest request) {

	    	return build(ErrorCode.ENDPOINT_NOT_FOUND,
	    	        "No endpoint " + request.getMethod() + " "
	    	                + request.getRequestURI(),
	    	        request, null);
	    }

	    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	    public ResponseEntity<ApiError> handleMethodNotAllowed(
	            HttpRequestMethodNotSupportedException ex,
	            HttpServletRequest request) {

	        return build(ErrorCode.METHOD_NOT_ALLOWED,
	                ex.getMessage(), request, null);
	    }

	    @ExceptionHandler(DataIntegrityViolationException.class)
	    public ResponseEntity<ApiError> handleDataIntegrity(
	            DataIntegrityViolationException ex,
	            HttpServletRequest request) {

	        log.warn("Data integrity violation on {} {}: {}",
	                request.getMethod(), request.getRequestURI(),
	                ex.getMostSpecificCause().getMessage());

	        return build(ErrorCode.DATA_CONFLICT,
	                "The request conflicts with existing data",
	                request, null);
	    }
	    @ExceptionHandler(OrderNotFoundException.class)
	    public ResponseEntity<ApiError> handleOrderNotFound(
	            OrderNotFoundException ex,
	            HttpServletRequest request) {

	        log.warn("Order not found: {}", ex.getMessage());

	        return build(
	                HttpStatus.NOT_FOUND,
	                "ORDER_NOT_FOUND",
	                ex.getMessage(),
	                request,
	                null
	        );
	    }

	    @ExceptionHandler(InvalidOrderStatusException.class)
	    public ResponseEntity<ApiError> handleInvalidOrderStatus(
	            InvalidOrderStatusException ex,
	            HttpServletRequest request) {

	        log.warn("Invalid order status: {}", ex.getMessage());

	        return build(
	                HttpStatus.CONFLICT,
	                "INVALID_ORDER_STATUS",
	                ex.getMessage(),
	                request,
	                null
	        );
	    }

	    @ExceptionHandler({
	        OptimisticLockingFailureException.class,
	        PessimisticLockingFailureException.class
	})
	public ResponseEntity<ApiError> handleLocking(
	        RuntimeException ex, HttpServletRequest request) {

	    return build(ErrorCode.CONCURRENT_MODIFICATION,
	            "The resource was modified concurrently, please retry",
	            request, null);
	}

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiError> handleUnexpected(
	            Exception ex, HttpServletRequest request) {

	        log.error("Unexpected error on {} {}",
	                request.getMethod(), request.getRequestURI(), ex);

	        return build(ErrorCode.INTERNAL_ERROR,
	                "An unexpected error occurred", request, null);
	    }

	    private ResponseEntity<ApiError> build(
	            ErrorCode code,
	            String message,
	            HttpServletRequest request,
	            Map<String, String> fieldErrors) {

	        return build(code.getStatus(), code.name(),
	                message, request, fieldErrors);
	    }

	    private ResponseEntity<ApiError> build(
	            HttpStatus status,
	            String errorCode,
	            String message,
	            HttpServletRequest request,
	            Map<String, String> fieldErrors) {

	        ApiError body = new ApiError(
	                Instant.now(),
	                status.value(),
	                status.getReasonPhrase(),
	                errorCode,
	                message,
	                request.getRequestURI(),
	                fieldErrors);

	        return ResponseEntity.status(status).body(body);
	    }

}
