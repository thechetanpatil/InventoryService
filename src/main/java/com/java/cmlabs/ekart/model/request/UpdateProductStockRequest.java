package com.java.cmlabs.ekart.model.request;

public record UpdateProductStockRequest(Long productId, Integer quantityUpdate, String operation) {
}
