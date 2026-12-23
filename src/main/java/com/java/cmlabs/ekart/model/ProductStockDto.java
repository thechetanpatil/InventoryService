package com.java.cmlabs.ekart.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductStockDto {

    private Long stockId;
    private Long productId;
    private String productName;
    private String productCategory;
    private BigDecimal costPrice;
    private BigDecimal sellingPrice;
    private Integer availableQuantity;
    private Integer minimumStockLevel;
}
