package com.java.cmlabs.ekart.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "product_stock")
public class ProductStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stock_id")
    private Long stockId;

    @Column(name = "product_id", nullable = false, unique = true)
    private Long productId;

    @Column(name = "available_quantity", nullable = false, columnDefinition = "INT CHECK(available_quantity >= 0)")
    private Integer availableQuantity;

    @Column(name = "reserved_quantity", nullable = false, columnDefinition = "INT CHECK(reserved_quantity >= 0)")
    private Integer reservedQuantity;

    @Column(name = "minimum_stock_level", nullable = false, columnDefinition = "INT CHECK(minimum_quantity >= 0)")
    private Integer minimumStockLevel;

    @Column(name = "updated_datetime", nullable = false)
    private Instant updateDate;

    @Column(name = "created_datetime", nullable = false)
    private Instant createdDate;
}
