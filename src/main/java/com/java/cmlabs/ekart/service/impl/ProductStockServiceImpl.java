package com.java.cmlabs.ekart.service.impl;

import com.java.cmlabs.ekart.entity.ProductStock;
import com.java.cmlabs.ekart.exception.ProductNotFoundException;
import com.java.cmlabs.ekart.model.ProductStockDto;
import com.java.cmlabs.ekart.model.request.UpdateProductStockRequest;
import com.java.cmlabs.ekart.repository.ProductStockRepository;
import com.java.cmlabs.ekart.service.ProductStockService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductStockServiceImpl implements ProductStockService {

    private final ProductStockRepository productStockRepository;

    public ProductStockServiceImpl(ProductStockRepository productStockRepository){
        this.productStockRepository = productStockRepository;
    }

    @Override
    public Optional<ProductStockDto> getProductStockByProductId(Long productId){
        return productStockRepository.getProductStock(productId);
    }

    @Override
    public List<ProductStockDto> getAllProductStockDetails() {
        return productStockRepository.getAllProductStock();
    }

    @Override
    @Transactional
    public void updateProductStock(UpdateProductStockRequest request) {
        ProductStock productStock = productStockRepository.getProductStockByProductId(
                request.productId())
                .orElseThrow(
                        () -> new ProductNotFoundException("No Product found for product Id: " + request.productId()
                        )
        );

        if(request.operation().equalsIgnoreCase("ADD")){
            productStockRepository.adjustAvailableQuantityAdd(request.productId(), request.quantityUpdate());
        }else{
            productStockRepository.adjustAvailableQuantitySubtract(request.productId(), request.quantityUpdate());
        }

    }
}
