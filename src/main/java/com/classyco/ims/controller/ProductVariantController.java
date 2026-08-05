package com.classyco.ims.controller;

import com.classyco.ims.entity.ProductVariant;
import com.classyco.ims.service.ProductVariantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product-variants")
public class ProductVariantController {

    @Autowired
    private ProductVariantService productVariantService;

    @PostMapping
    public ProductVariant saveProductVariant(@RequestBody ProductVariant productVariant) {
        return productVariantService.saveProductVariant(productVariant);
    }

    @GetMapping
    public List<ProductVariant> getAllProductVariants() {
        return productVariantService.getAllProductVariants();
    }
    @GetMapping("/low-stock")
    public List<ProductVariant> getLowStockProducts() {
        return productVariantService.getLowStockProducts();
    }

    @GetMapping("/{id}")
    public Optional<ProductVariant> getProductVariantById(@PathVariable Long id) {
        return productVariantService.getProductVariantById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProductVariant(@PathVariable Long id) {
        productVariantService.deleteProductVariant(id);
    }
}