package com.training.demo.saga;

import com.training.demo.entity.SagaStep;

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
public class CompensatingAction {
	
	 private SagaStep step;

	 private Runnable action;

}
