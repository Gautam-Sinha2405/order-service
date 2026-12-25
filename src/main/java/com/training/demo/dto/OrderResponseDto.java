package com.training.demo.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import com.training.demo.entity.OrderStatus;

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
public class OrderResponseDto {
	private Long id;

    private Long customerId;

    private OrderStatus status;

    private BigDecimal totalAmount;

    private String failureReason;

    private List<OrderItemResponseDto> items;

    private Instant createdAt;

    private Instant updatedAt;


}
