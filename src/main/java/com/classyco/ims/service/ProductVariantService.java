package com.classyco.ims.service;

import com.classyco.ims.entity.ProductVariant;
import com.classyco.ims.repository.ProductVariantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductVariantService {

    @Autowired
    private ProductVariantRepository productVariantRepository;

    public ProductVariant saveProductVariant(ProductVariant productVariant) {
        return productVariantRepository.save(productVariant);
    }

    public List<ProductVariant> getAllProductVariants() {
        return productVariantRepository.findAll();
    }
    public List<ProductVariant> getLowStockProducts() {
        return productVariantRepository.findLowStockProducts();
    }

    public Optional<ProductVariant> getProductVariantById(Long id) {
        return productVariantRepository.findById(id);
    }

    public void deleteProductVariant(Long id) {
        productVariantRepository.deleteById(id);
    }
}