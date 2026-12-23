package com.java.cmlabs.ekart.service.impl;

import com.java.cmlabs.ekart.model.ProductStockDto;
import com.java.cmlabs.ekart.repository.ProductStockRepository;
import com.java.cmlabs.ekart.service.ProductStockService;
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
}
