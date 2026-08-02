package com.classyco.ims.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock_movements")
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movementId;

    @ManyToOne
    @JoinColumn(name = "variant_id")
    private ProductVariant productVariant;

    @Enumerated(EnumType.STRING)
    private MovementType movementType;

    @Enumerated(EnumType.STRING)
    private MovementReason movementReason;

    private Integer quantity;

    private String remarks;

    private LocalDateTime movementDate = LocalDateTime.now();

    public StockMovement() {
    }

    // Generate Getters and Setters
}
