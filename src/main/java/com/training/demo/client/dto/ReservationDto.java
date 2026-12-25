package com.training.demo.client.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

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
public class ReservationDto {
	
	 	private Long reservationId;

	    private Long orderId;

	    private String status;

	    private List<ReservationItemDto> items;

	    private BigDecimal totalAmount;

	    private Instant createdAt;

}
