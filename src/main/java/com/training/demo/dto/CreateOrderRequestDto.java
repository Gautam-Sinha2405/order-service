package com.training.demo.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class CreateOrderRequestDto {
	 	@NotNull(message = "Customer ID is required")
	    private Long customerId;

	    @NotEmpty(message = "Order must contain at least one item")
	    @Size(max = 20, message = "Maximum 20 items are allowed")
	    private List<@Valid OrderItemRequestDto> items;

}
