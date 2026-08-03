package com.classyco.ims.controller;

import com.classyco.ims.entity.StockMovement;
import com.classyco.ims.service.StockMovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/stock-movements")
public class StockMovementController {

    @Autowired
    private StockMovementService stockMovementService;

    @PostMapping
    public StockMovement saveStockMovement(@RequestBody StockMovement stockMovement) {
        return stockMovementService.saveStockMovement(stockMovement);
    }

    @GetMapping
    public List<StockMovement> getAllStockMovements() {
        return stockMovementService.getAllStockMovements();
    }

    @GetMapping("/{id}")
    public Optional<StockMovement> getStockMovementById(@PathVariable Long id) {
        return stockMovementService.getStockMovementById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteStockMovement(@PathVariable Long id) {
        stockMovementService.deleteStockMovement(id);
    }
}