package com.classyco.ims.service;

import com.classyco.ims.dto.DeadStockReportDTO;
import com.classyco.ims.dto.StockMovementForm;
import com.classyco.ims.entity.MovementType;
import com.classyco.ims.entity.ProductVariant;
import com.classyco.ims.entity.StockMovement;
import com.classyco.ims.exception.InsufficientStockException;
import com.classyco.ims.repository.ProductVariantRepository;
import com.classyco.ims.repository.StockMovementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class StockMovementService {

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private ProductVariantRepository productVariantRepository;

    public StockMovement saveStockMovement(StockMovement stockMovement) {
        return stockMovementRepository.save(stockMovement);
    }

    public List<StockMovement> getAllStockMovements() {
        return stockMovementRepository.findAll();
    }

    public Optional<StockMovement> getStockMovementById(Long id) {
        return stockMovementRepository.findById(id);
    }

    public void deleteStockMovement(Long id) {
        stockMovementRepository.deleteById(id);
    }

    @Transactional
    public StockMovement recordMovement(StockMovementForm form) {

        ProductVariant variant = productVariantRepository.findById(form.getVariantId())
                .orElseThrow(() -> new RuntimeException("Product Variant not found"));

        // Business Logic
        if (form.getType() == MovementType.IN) {

            variant.setQuantityInStock(
                    variant.getQuantityInStock() + form.getQuantity());

        } else if (form.getType() == MovementType.OUT) {

            if (variant.getQuantityInStock() < form.getQuantity()) {
                throw new InsufficientStockException("Insufficient Stock");
            }

            variant.setQuantityInStock(
                    variant.getQuantityInStock() - form.getQuantity());

        } else if (form.getType() == MovementType.ADJUSTMENT) {

            variant.setQuantityInStock(form.getQuantity());
        }

        // Save updated stock
        productVariantRepository.save(variant);

        // Create Stock Movement Record
        StockMovement movement = new StockMovement();
        movement.setProductVariant(variant);
        movement.setMovementType(form.getType());
        movement.setMovementReason(form.getReason());
        movement.setQuantity(form.getQuantity());
        movement.setRemarks(form.getNote());

        return stockMovementRepository.save(movement);
    }

    // Dead Stock Report
    public List<DeadStockReportDTO> getDeadStockReport() {

        List<StockMovement> movements =
                stockMovementRepository.findAllByOrderByMovementDateDesc();

        List<DeadStockReportDTO> report = new ArrayList<>();

        Set<Long> processedVariants = new HashSet<>();

        for (StockMovement movement : movements) {

            Long variantId = movement.getProductVariant().getVariantId();

            if (processedVariants.contains(variantId)) {
                continue;
            }

            processedVariants.add(variantId);

            long inactiveDays = ChronoUnit.DAYS.between(
                    movement.getMovementDate(),
                    LocalDateTime.now()
            );

            if (inactiveDays > 180) {

                DeadStockReportDTO dto = new DeadStockReportDTO();

                dto.setProductName(movement.getProductVariant().getProduct().getProductName());
                dto.setSize(movement.getProductVariant().getSize().name());
                dto.setColor(movement.getProductVariant().getColor());
                dto.setQuantityInStock(movement.getProductVariant().getQuantityInStock());
                dto.setLastMovementDate(movement.getMovementDate());
                dto.setDaysInactive(inactiveDays);

                report.add(dto);
            }
        }

        return report;
    }
}