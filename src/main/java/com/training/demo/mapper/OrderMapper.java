package com.training.demo.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.training.demo.dto.CreateOrderRequestDto;
import com.training.demo.dto.OrderItemRequestDto;
import com.training.demo.dto.OrderItemResponseDto;
import com.training.demo.dto.OrderResponseDto;
import com.training.demo.dto.SagaStepLogResponseDto;
import com.training.demo.entity.Order;
import com.training.demo.entity.OrderItem;
import com.training.demo.entity.SagaStepLog;

@Mapper(componentModel = "spring")
public interface OrderMapper {
	  	@Mapping(target = "id", ignore = true)
	    @Mapping(target = "status", constant = "PENDING")
	    @Mapping(target = "totalAmount", ignore = true)
	    @Mapping(target = "failureReason", ignore = true)
	    @Mapping(target = "items", source = "items")
	    @Mapping(target = "createdAt", ignore = true)
	    @Mapping(target = "updatedAt", ignore = true)
	    @Mapping(target = "version", ignore = true)
	    Order toEntity(CreateOrderRequestDto request);

	    @Mapping(target = "id", ignore = true)
	    @Mapping(target = "order", ignore = true)
	    @Mapping(target = "sku", ignore = true)
	    @Mapping(target = "productName", ignore = true)
	    @Mapping(target = "unitPrice", ignore = true)
	    @Mapping(target = "lineTotal", ignore = true)
	    @Mapping(target = "quantity", source = "quantity")
	    OrderItem toEntity(OrderItemRequestDto request);

	    OrderResponseDto toResponse(Order order);

	    @Mapping(target = "quantity", source = "quantity")

	    OrderItemResponseDto toResponse(OrderItem item);

	    SagaStepLogResponseDto toResponse(SagaStepLog log);

	    List<OrderResponseDto> toResponseList(List<Order> orders);

	    List<SagaStepLogResponseDto> toLogResponseList(List<SagaStepLog> logs);
	    
	    @AfterMapping
	    default void linkOrderItems(@MappingTarget Order order) {

	        if (order.getItems() != null) {

	            for (OrderItem item : order.getItems()) {
	                item.setOrder(order);
	            }
	        }
	    }

}
