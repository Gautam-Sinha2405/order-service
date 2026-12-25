package com.training.demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.training.demo.dto.CreateOrderRequestDto;
import com.training.demo.dto.OrderResponseDto;
import com.training.demo.dto.SagaStepLogResponseDto;
import com.training.demo.entity.OrderStatus;
import com.training.demo.service.OrderService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
	private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDto> placeOrder(
            @Valid @RequestBody CreateOrderRequestDto request) {

        OrderResponseDto order = orderService.placeOrder(request);

        return ResponseEntity
                .created(URI.create("/api/orders/" + order.getId()))
                .body(order);
    }

    @GetMapping("/{orderId}")
    public OrderResponseDto get(
            @PathVariable @Positive Long orderId) {

        return orderService.getOrder(orderId);
    }

    @GetMapping
    public List<OrderResponseDto> list(
            @RequestParam(required = false) @Positive Long customerId,
            @RequestParam(required = false) OrderStatus status) {

        return orderService.getOrders(customerId, status);
    }
    

    @GetMapping("/{orderId}/saga-logs")
    public List<SagaStepLogResponseDto> sagaLog(
            @PathVariable @Positive Long orderId) {

        return orderService.getSagaLog(orderId);
    }

}
