package com.classyco.ims.repository;

import com.classyco.ims.entity.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

import org.springframework.data.jpa.repository.Query;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {

    @Query("SELECT pv FROM ProductVariant pv WHERE pv.quantityInStock <= pv.reorderLevel")
    List<ProductVariant> findLowStockProducts();
}