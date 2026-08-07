package com.classyco.ims.service;

import com.classyco.ims.dto.DashboardDTO;
import com.classyco.ims.repository.CategoryRepository;
import com.classyco.ims.repository.ProductRepository;
import com.classyco.ims.repository.ProductVariantRepository;
import com.classyco.ims.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductVariantRepository productVariantRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private StockMovementService stockMovementService;

    public DashboardDTO getDashboardData() {

        DashboardDTO dashboard = new DashboardDTO();

        dashboard.setTotalProducts(productRepository.count());

        dashboard.setTotalVariants(productVariantRepository.count());

        dashboard.setTotalCategories(categoryRepository.count());

        dashboard.setTotalSuppliers(supplierRepository.count());

        dashboard.setLowStockItems(
                (long) productVariantRepository.findLowStockProducts().size()
        );

        dashboard.setDeadStockItems(
                (long) stockMovementService.getDeadStockReport().size()
        );

        return dashboard;
    }
}