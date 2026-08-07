package com.classyco.ims.dto;

public class DashboardDTO {

    private Long totalProducts;
    private Long totalVariants;
    private Long totalCategories;
    private Long totalSuppliers;
    private Long lowStockItems;
    private Long deadStockItems;

    public DashboardDTO() {
    }

    public Long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(Long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public Long getTotalVariants() {
        return totalVariants;
    }

    public void setTotalVariants(Long totalVariants) {
        this.totalVariants = totalVariants;
    }

    public Long getTotalCategories() {
        return totalCategories;
    }

    public void setTotalCategories(Long totalCategories) {
        this.totalCategories = totalCategories;
    }

    public Long getTotalSuppliers() {
        return totalSuppliers;
    }

    public void setTotalSuppliers(Long totalSuppliers) {
        this.totalSuppliers = totalSuppliers;
    }

    public Long getLowStockItems() {
        return lowStockItems;
    }

    public void setLowStockItems(Long lowStockItems) {
        this.lowStockItems = lowStockItems;
    }

    public Long getDeadStockItems() {
        return deadStockItems;
    }

    public void setDeadStockItems(Long deadStockItems) {
        this.deadStockItems = deadStockItems;
    }
}