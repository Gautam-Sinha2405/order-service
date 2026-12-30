package com.training.demo.saga;

import com.training.demo.exception.ErrorCode;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import org.springframework.stereotype.Component;

import com.training.demo.client.CustomerServiceClient;
import com.training.demo.client.InventoryServiceClient;
import com.training.demo.client.dto.CustomerRequestDto;
import com.training.demo.client.dto.ReservationDto;
import com.training.demo.client.dto.ReservationItemRequest;
import com.training.demo.client.dto.ReserveStockRequest;
import com.training.demo.client.dto.WalletDebitRequest;
import com.training.demo.client.dto.WalletRefundRequest;
import com.training.demo.dto.CreateOrderRequestDto;
import com.training.demo.dto.OrderResponseDto;
import com.training.demo.entity.SagaStep;
import com.training.demo.exception.ApiException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.training.demo.exception.ErrorCode;
import com.training.demo.exception.OrderProcessingException;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderSagaOrchestrator {
	
	private final OrderStateService stateService;
    private final CustomerServiceClient customerClient;
    private final InventoryServiceClient inventoryClient;

    public OrderResponseDto placeOrder(CreateOrderRequestDto request) {

        Long orderId = stateService.createPendingOrder(request);
        Long customerId = request.getCustomerId();

        Deque<CompensatingAction> compensations = new ArrayDeque<>();

        SagaStep currentStep = SagaStep.VALIDATE_CUSTOMER;

        log.info("Saga started for order {}", orderId);

        try {

            // Step 1: Validate customer
            CustomerRequestDto customer = customerClient.getCustomer(customerId);

            if (!customer.isActive()) {
                throw new ApiException(
                        ErrorCode.CUSTOMER_INACTIVE,
                        "Customer " + customerId + " is inactive");
            }

            stateService.logSuccess(orderId, currentStep, null);

         // Step 2: Reserve inventory
            currentStep = SagaStep.RESERVE_INVENTORY;

            ReservationDto reservation = inventoryClient.reserve(
                    new ReserveStockRequest(
                            orderId,
                            toReservationItems(request)));

            // Register compensation only after successful reservation
            compensations.push(new CompensatingAction(
                    currentStep,
                    () -> inventoryClient.release(orderId)));

            BigDecimal total = stateService.markInventoryReserved(orderId, reservation);
            
         // Step 3: Debit wallet
            currentStep = SagaStep.DEBIT_WALLET;

            customerClient.debit(
                    customerId,
                    new WalletDebitRequest(
                            total,
                            String.valueOf(orderId)));

            // Register refund compensation only after successful debit
            compensations.push(new CompensatingAction(
                    currentStep,
                    () -> customerClient.refund(
                            customerId,
                            new WalletRefundRequest(orderId))));

            stateService.markPaymentCompleted(orderId);

            // Step 4: Confirm inventory
            currentStep = SagaStep.CONFIRM_INVENTORY;

            inventoryClient.confirm(orderId);

            OrderResponseDto confirmed =
                    stateService.markConfirmed(orderId);

            log.info("Saga completed for order {}", orderId);

            return confirmed;

        } catch (RuntimeException ex) {

            SagaFailure failure = SagaFailure.from(ex);

            log.warn(
                    "Saga for order {} failed at {}: [{}] {}",
                    orderId,
                    currentStep,
                    failure.getErrorCode(),
                    failure.getMessage());

            stateService.logFailure(
                    orderId,
                    currentStep,
                    failure.getMessage());

            boolean compensated =
                    compensate(orderId, compensations);

            stateService.markFailed(
                    orderId,
                    failure.reason(),
                    compensated);

            throw new OrderProcessingException(
                    orderId,
                    currentStep,
                    failure.getStatus(),
                    failure.getErrorCode(),
                    failure.getMessage());
        }
    }

    private boolean compensate(
            Long orderId,
            Deque<CompensatingAction> compensations) {

        boolean allSucceeded = true;

        while (!compensations.isEmpty()) {

            CompensatingAction compensation =
                    compensations.pop();

            try {

                compensation.getAction().run();

                stateService.logCompensation(
                        orderId,
                        compensation.getStep(),
                        true,
                        null);

            } catch (RuntimeException ex) {

                allSucceeded = false;

                log.error(
                        "Compensation {} failed for order {}: {}",
                        compensation.getStep(),
                        orderId,
                        ex.getMessage());

                stateService.logCompensation(
                        orderId,
                        compensation.getStep(),
                        false,
                        ex.getMessage());
            }
        }

        return allSucceeded;
    }

    private List<ReservationItemRequest> toReservationItems(
            CreateOrderRequestDto request) {

        return request.getItems().stream()
                .map(item -> new ReservationItemRequest(
                        item.getProductId(),
                        item.getQuantity()))
                .toList();
    }

}
