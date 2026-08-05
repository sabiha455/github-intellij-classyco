package com.classyco.ims.repository;

import com.classyco.ims.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {
    List<StockMovement> findByMovementDateBefore(LocalDateTime date);
    List<StockMovement> findAllByOrderByMovementDateDesc();
}