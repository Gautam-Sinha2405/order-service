package com.training.demo.client.dto;

import java.math.BigDecimal;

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
public class WalletTransactionDto {
	

    private Long id;

    private Long customerId;

    private Long orderId;

    private String type;

    private BigDecimal amount;

    private BigDecimal balanceAfter;


}
