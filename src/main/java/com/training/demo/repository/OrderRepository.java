package com.training.demo.repository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.training.demo.entity.Order;
import com.training.demo.entity.OrderStatus;

public interface OrderRepository extends JpaRepository<Order, Long>{
	 	@EntityGraph(attributePaths = "items")
	    Optional<Order> findWithItemsById(Long id);

	    @EntityGraph(attributePaths = "items")
	    List<Order> findAllByOrderByCreatedAtDesc();

	    @EntityGraph(attributePaths = "items")
	    List<Order> findByCustomerIdOrderByCreatedAtDesc(Long customerId);

	    @EntityGraph(attributePaths = "items")
	    List<Order> findByStatusOrderByCreatedAtDesc(OrderStatus status);

	    @EntityGraph(attributePaths = "items")
	    List<Order> findByCustomerIdAndStatusOrderByCreatedAtDesc(
	            Long customerId, OrderStatus status);

	    List<Order> findTop50ByStatusInAndUpdatedAtBeforeOrderByUpdatedAtAsc(
	            Collection<OrderStatus> statuses, Instant before);

}
