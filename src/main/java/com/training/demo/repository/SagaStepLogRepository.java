package com.training.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.training.demo.entity.SagaStepLog;

public interface SagaStepLogRepository extends JpaRepository<SagaStepLog, Long> {
	
	List<SagaStepLog> findByOrderIdOrderByIdAsc(Long orderId);

}
