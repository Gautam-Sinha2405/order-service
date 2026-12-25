package com.training.demo.dto;

import java.time.Instant;

import com.training.demo.entity.SagaAction;
import com.training.demo.entity.SagaStep;
import com.training.demo.entity.SagaStepStatus;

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
public class SagaStepLogResponseDto {
	
	private Long id;

    private Long orderId;

    private SagaStep step;

    private SagaAction action;

    private SagaStepStatus status;

    private String message;

    private Instant createdAt;

}
