package com.training.demo.client.dto;

import java.math.BigDecimal;
import java.time.Instant;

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
public class CustomerRequestDto {
	
	 	private Long id;

	    private String firstName;

	    private String lastName;

	    private String email;

	    private String phoneNumber;

	    private String status;

	    private BigDecimal walletBalance;

	    private Instant createdAt;

	    private Instant updatedAt;

	    public boolean isActive() {
	        return "ACTIVE".equals(status);
	    }

}
