package com.classyco.ims.dto;

import com.classyco.ims.entity.MovementReason;
import com.classyco.ims.entity.MovementType;

public class StockMovementForm {

    private Long variantId;
    private MovementType type;
    private MovementReason reason;
    private Integer quantity;
    private String note;

    public StockMovementForm() {
    }

    public Long getVariantId() {
        return variantId;
    }

    public void setVariantId(Long variantId) {
        this.variantId = variantId;
    }

    public MovementType getType() {
        return type;
    }

    public void setType(MovementType type) {
        this.type = type;
    }

    public MovementReason getReason() {
        return reason;
    }

    public void setReason(MovementReason reason) {
        this.reason = reason;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}