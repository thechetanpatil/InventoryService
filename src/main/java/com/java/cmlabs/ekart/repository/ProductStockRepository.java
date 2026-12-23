package com.java.cmlabs.ekart.repository;

import com.java.cmlabs.ekart.entity.ProductStock;
import com.java.cmlabs.ekart.model.ProductStockDto;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductStockRepository extends JpaRepository<ProductStock, Long> {

    @Query(value = "SELECT " +
            "    ps.stock_id AS stockId, " +
            "    pd.product_id AS productId, " +
            "    pd.product_name AS productName, " +
            "    pd.category_name AS productCategory, " +
            "    pp.cost_price AS costPrice, " +
            "    pp.selling_price AS sellingPrice, " +
            "    ps.available_quantity AS availableQuantity, " +
            "    ps.minimum_stock_level AS minimumStockLevel " +
            "FROM products pd " +
            "INNER JOIN product_stock ps ON pd.product_id = ps.product_id " +
            "INNER JOIN product_prices pp ON pd.product_id = pp.product_id " +
            "WHERE pd.product_id = :productId", nativeQuery = true)
    Optional<ProductStockDto> getProductStock(@Param("productId") Long productId);

    @Query(value = "SELECT " +
            "    ps.stock_id AS stockId, " +
            "    pd.product_id AS productId, " +
            "    pd.product_name AS productName, " +
            "    pd.category_name AS productCategory, " +
            "    pp.cost_price AS costPrice, " +
            "    pp.selling_price AS sellingPrice, " +
            "    ps.available_quantity AS availableQuantity, " +
            "    ps.minimum_stock_level AS minimumStockLevel " +
            "FROM products pd " +
            "INNER JOIN product_stock ps ON pd.product_id = ps.product_id " +
            "INNER JOIN product_prices pp ON pd.product_id = pp.product_id ", nativeQuery = true)
    List<ProductStockDto> getAllProductStock();

    @Query(value ="select * from product_stock ps where ps.product_id = :productId", nativeQuery = true)
    Optional<ProductStock> getProductStockByProductId(@Param("productId") Long productId);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
    UPDATE ProductStock ps
    SET ps.availableQuantity = ps.availableQuantity + :delta
    WHERE ps.productId = :productId
      AND ps.availableQuantity + :delta >= 0
    """)
    void adjustAvailableQuantityAdd(@Param("productId") Long productId, @Param("delta") Integer delta);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
    UPDATE ProductStock ps
    SET ps.availableQuantity = ps.availableQuantity - :delta
    WHERE ps.productId = :productId
      AND ps.availableQuantity + :delta >= 0
    """)
    void adjustAvailableQuantitySubtract(@Param("productId") Long productId, @Param("delta") Integer delta);


}
