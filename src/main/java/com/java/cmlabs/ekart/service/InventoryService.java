package com.java.cmlabs.ekart.service;


import com.java.cmlabs.ekart.entity.Products;

import java.util.List;

public interface InventoryService {

    List<Products> getProductsList();

    List<Products> getProductById(Long productId);
}
