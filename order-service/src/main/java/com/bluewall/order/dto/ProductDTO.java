// File: src/main/java/com/bluewall/order/dto/ProductDTO.java
package com.bluewall.order.dto;

import java.math.BigDecimal;

public class ProductDTO {

    private String productId;
    private String sku;
    private String name;
    private String description;
    private String categoryId;
    private String brandId;
    private Boolean prescriptionRequired;
    private String dosageForm;
    private String strength;
    private String packSize;
    private BigDecimal price;
    private BigDecimal mrp;
    private Integer stockQuantity;
    private String imageUrl;
    private Boolean isActive;

    // No-arg constructor
    public ProductDTO() {
    }

    // All-args constructor
    public ProductDTO(String productId, String sku, String name, String description, String categoryId,
            String brandId, Boolean prescriptionRequired, String dosageForm, String strength,
            String packSize, BigDecimal price, BigDecimal mrp, Integer stockQuantity,
            String imageUrl, Boolean isActive) {
        this.productId = productId;
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.prescriptionRequired = prescriptionRequired;
        this.dosageForm = dosageForm;
        this.strength = strength;
        this.packSize = packSize;
        this.price = price;
        this.mrp = mrp;
        this.stockQuantity = stockQuantity;
        this.imageUrl = imageUrl;
        this.isActive = isActive;
    }

    // Getters and Setters
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public Boolean getPrescriptionRequired() {
        return prescriptionRequired;
    }

    public void setPrescriptionRequired(Boolean prescriptionRequired) {
        this.prescriptionRequired = prescriptionRequired;
    }

    public String getDosageForm() {
        return dosageForm;
    }

    public void setDosageForm(String dosageForm) {
        this.dosageForm = dosageForm;
    }

    public String getStrength() {
        return strength;
    }

    public void setStrength(String strength) {
        this.strength = strength;
    }

    public String getPackSize() {
        return packSize;
    }

    public void setPackSize(String packSize) {
        this.packSize = packSize;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getMrp() {
        return mrp;
    }

    public void setMrp(BigDecimal mrp) {
        this.mrp = mrp;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
