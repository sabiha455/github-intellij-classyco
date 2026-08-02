package com.classyco.ims.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_variants")
public class ProductVariant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long variantId;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Enumerated(EnumType.STRING)
    private Size size;

    private String color;

    private Integer quantityInStock;

    private Integer reorderLevel;

    public ProductVariant() {
    }

    // Generate Getters and Setters
}