package com.training.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.training.demo.dto.CreateOrderRequestDto;
import com.training.demo.dto.OrderResponseDto;
import com.training.demo.dto.SagaStepLogResponseDto;
import com.training.demo.entity.OrderStatus;
import com.training.demo.exception.ApiException;
import com.training.demo.exception.ErrorCode;
import com.training.demo.mapper.OrderMapper;
import com.training.demo.repository.OrderRepository;
import com.training.demo.repository.SagaStepLogRepository;
import com.training.demo.saga.OrderSagaOrchestrator;
import com.training.demo.service.OrderService;


import com.training.demo.entity.Order;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{
	
	 	private final OrderSagaOrchestrator orchestrator;
	    private final OrderRepository orderRepository;
	    private final SagaStepLogRepository logRepository;
	    private final OrderMapper orderMapper;

	    @Override
	    public OrderResponseDto placeOrder(CreateOrderRequestDto request) {
	        return orchestrator.placeOrder(request);
	    }

	    @Override
	    @Transactional(readOnly = true)
	    public OrderResponseDto getOrder(Long orderId) {
	        return orderMapper.toResponse(findOrder(orderId));
	    }

	    @Override
	    @Transactional(readOnly = true)
	    public List<OrderResponseDto> getOrders(
	            Long customerId, OrderStatus status) {

	        List<Order> orders;

	        if (customerId != null && status != null) {
	            orders = orderRepository
	                    .findByCustomerIdAndStatusOrderByCreatedAtDesc(
	                            customerId, status);

	        } else if (customerId != null) {
	            orders = orderRepository
	                    .findByCustomerIdOrderByCreatedAtDesc(customerId);

	        } else if (status != null) {
	            orders = orderRepository
	                    .findByStatusOrderByCreatedAtDesc(status);

	        } else {
	            orders = orderRepository
	                    .findAllByOrderByCreatedAtDesc();
	        }

	        return orderMapper.toResponseList(orders);
	    }

	    @Override
	    @Transactional(readOnly = true)
	    public List<SagaStepLogResponseDto> getSagaLog(Long orderId) {

	        findOrder(orderId);

	        return orderMapper.toLogResponseList(
	                logRepository.findByOrderIdOrderByIdAsc(orderId));
	    }

	    private Order findOrder(Long orderId) {

	        return orderRepository.findWithItemsById(orderId)
	                .orElseThrow(() -> ApiException.notFound(
	                        ErrorCode.ORDER_NOT_FOUND,
	                        "Order",
	                        orderId));
	    }

}
