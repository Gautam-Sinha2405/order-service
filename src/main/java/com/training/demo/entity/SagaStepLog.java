package com.training.demo.entity;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "saga_step_logs")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SagaStepLog {
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "order_id", nullable = false)
	    private Long orderId;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private SagaStep step;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private SagaAction action;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private SagaStepStatus status;

	    @Column(length = 1000)
	    private String message;

	    @CreationTimestamp
	    @Column(name = "created_at", updatable = false)
	    private Instant createdAt;

}
