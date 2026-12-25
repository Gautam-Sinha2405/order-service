package com.training.demo.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
public class OrderItem {
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "order_id", nullable = false)
	    private Order order;

	    @Column(name = "product_id", nullable = false)
	    private UUID  productId;
	    @Column(nullable = false)
	    private Integer quantity;

	    private String sku;

	    @Column(name = "product_name", nullable = true)
	    private String productName;

	    @Column(name = "unit_price", precision = 12, scale = 2, nullable = true)
	    private BigDecimal unitPrice;

	    @Column(name = "line_total", precision = 12, scale = 2, nullable = true)
	    private BigDecimal lineTotal;

}
