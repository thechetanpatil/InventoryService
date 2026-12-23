package com.java.cmlabs.ekart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "product_prices")
@AllArgsConstructor
@NoArgsConstructor
public class ProductPrices {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "price_id")
    private Long priceId;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "cost_price", nullable = false, precision = 12, scale = 2, columnDefinition = "BIGINT CHECK (cost_price >= 0)")
    private BigDecimal costPrice;

    @Column(name = "selling_price", nullable = false, precision = 12, scale = 2, columnDefinition = "BIGINT CHECK (selling_price >= 0)")
    private BigDecimal sellingPrice;

    @Column(name = "discount_percentage", nullable = false, precision = 5, scale = 2, columnDefinition = "BIGINT CHECK (discount_percentage >= 0 AND discount_percentage <= 100)")
    private BigDecimal discountPercentage;

    @Column(name = "currency_code", nullable = false, columnDefinition = "CHAR(3) DEFAULT 'INR'")
    private String currencyCode;


    @Column(name = "is_current_price", nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean isCurrentPrice;

    @Column(name = "updated_timestamp", nullable = false)
    private Instant updatedDate;

    @Column(name = "current_datetime", nullable = false)
    private Instant createdDate;
    //price_id	product_id	cost_price	selling_price	discount_percentage	currency_code	is_current_price	updated_timestamp
}
