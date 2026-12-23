package com.java.cmlabs.ekart.service.impl;

import com.java.cmlabs.ekart.entity.Products;
import com.java.cmlabs.ekart.repository.ProductRepository;
import com.java.cmlabs.ekart.service.InventoryService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productsRepository;

    InventoryServiceImpl(ProductRepository productsRepository){
        this.productsRepository = productsRepository;
    }

    @Override
    public List<Products> getProductsList(){
        return productsRepository.findAll();
    }

    @Override
    public List<Products> getProductById(Long productId){

        return productsRepository.findProductByProductId(productId);
    }

}
