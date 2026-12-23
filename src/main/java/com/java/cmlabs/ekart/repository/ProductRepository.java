package com.java.cmlabs.ekart.repository;

import com.java.cmlabs.ekart.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Products, Long> {


    @Query(value = "select * from products where product_id = :productId", nativeQuery = true)
    List<Products> findProductByProductId(@Param("productId") Long productId);

}
