package com.classyco.ims.service;

import com.classyco.ims.entity.StockMovement;
import com.classyco.ims.repository.StockMovementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockMovementService {

    @Autowired
    private StockMovementRepository stockMovementRepository;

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
}