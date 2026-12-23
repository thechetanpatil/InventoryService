package com.java.cmlabs.ekart.service;

import com.java.cmlabs.ekart.model.ProductStockDto;
import com.java.cmlabs.ekart.model.request.UpdateProductStockRequest;

import java.util.List;
import java.util.Optional;

public interface ProductStockService {

    Optional<ProductStockDto> getProductStockByProductId(Long productID);
    List<ProductStockDto> getAllProductStockDetails();
//    ProductStock updateProductStock(Long productId, Long productQuantity);
    void updateProductStock(UpdateProductStockRequest request);
}
