package com.java.cmlabs.ekart.controller;

import com.java.cmlabs.ekart.entity.Products;
import com.java.cmlabs.ekart.model.ProductStockDto;
import com.java.cmlabs.ekart.model.request.UpdateProductStockRequest;
import com.java.cmlabs.ekart.service.InventoryService;
import com.java.cmlabs.ekart.service.ProductStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/inventoryService/api")
public class InventoryController {

    private final InventoryService inventoryService;
    private final ProductStockService productStockService;

    InventoryController(InventoryService inventoryService, ProductStockService productStockService){

        this.inventoryService = inventoryService;
        this.productStockService = productStockService;
    }

    @GetMapping(value = "/test")
    public String test(){
        return "application is live";
    }

    @GetMapping(value = "/getAllProducts")
    public List<Products> getProductsList(){
        return inventoryService.getProductsList();
    }

    @GetMapping(value = "/getProductByProductId/{productId}")
    public List<Products> getProductByProductId(@PathVariable Long productId){
        System.out.println(productId);
        return inventoryService.getProductById(productId);
    }

    @GetMapping(value = "/getProductStockDetails/{productId}")
    public ProductStockDto getProductStock(@PathVariable Long productId){
        return productStockService.getProductStockByProductId(productId).get();
    }

    @GetMapping(value = "/getProductStockDetails")
    public List<ProductStockDto> getProductDetails(){
     return productStockService.getAllProductStockDetails();
    }

    @PatchMapping(value = "/updateInventoryStock")
    public ResponseEntity<?> updateInventoryStock(@RequestBody UpdateProductStockRequest request){
        System.out.println(request);
        productStockService.updateProductStock(request);
        return ResponseEntity.noContent().build();
    }
}
