package com.java.cmlabs.ekart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name ="products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="product_id")
    private long productId;

    @Column(name ="product_code", nullable = false, unique = true, length = 100)
    private String productCode;

    @Column(name = "product_name", nullable = false, length = 255)
    private String productName;

    @Column(name = "product_description", columnDefinition = "TEXT")
    private String productDescription;

    @Column(name = "category_name", length = 100)
    private String categoryName;

    @Column(name = "is_active")
    private boolean isActive;

    @Column(name = "created_timestamp", nullable = false)
    private Instant createdDate;

    @Column(name = "updated_timestamp", nullable = false)
    private Instant updatedDate;

}
