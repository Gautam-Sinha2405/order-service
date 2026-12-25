package com.training.demo.service;

import java.util.List;

import com.training.demo.dto.CreateOrderRequestDto;
import com.training.demo.dto.OrderResponseDto;
import com.training.demo.dto.SagaStepLogResponseDto;
import com.training.demo.entity.OrderStatus;

public interface OrderService {
	
	 	OrderResponseDto placeOrder(CreateOrderRequestDto request);

	    OrderResponseDto getOrder(Long orderId);

	    List<OrderResponseDto> getOrders(Long customerId, OrderStatus status);

	    List<SagaStepLogResponseDto> getSagaLog(Long orderId);

}
