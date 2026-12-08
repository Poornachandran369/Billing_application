package com.poorna.store_billing.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;


@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name can not be blank")
    @Size(min = 3, max = 50, message = "Product name must be between 3 and 50 characters." )
    private String productName;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.00", message = "Product price cannot be negative")
    private BigDecimal unitPrice;

    @NotNull(message = "Product quantity can not be blank")
    @Min(value = 0, message = "StockQuantity can not be less then 0")
    private Integer stockQuantity;

    @NotBlank(message = "SKU cannot be blank")
    @Column(unique = true)
    @Size(max = 50, message = "SKU cannot exceed 50 characters")
    @Pattern(
            regexp = "^[A-Za-z0-9]+(-[A-Za-z0-9]+)*$",
            message = "SKU can contain only letters, numbers, and single hyphens between sections"
    )
    private String sku;

    @Size(max = 250, message = "Description cannot exceed 250 characters")
    private String description;

    @NotNull(message = "Product active status cannot be null")
    @Column(nullable = false)
    private Boolean isActive = true;

    public @NotNull(message = "Product price is required") @DecimalMin(value = "0.00", message = "Product price cannot be negative") BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(@NotNull(message = "Product price is required") @DecimalMin(value = "0.00", message = "Product price cannot be negative") BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public @NotNull(message = "Product quantity can not be blank") @Min(value = 0, message = "StockQuantity can not be less then 0") Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(@NotNull(message = "Product quantity can not be blank") @Min(value = 0, message = "StockQuantity can not be less then 0") Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public @NotBlank(message = "SKU cannot be blank") @Size(max = 50, message = "SKU cannot exceed 50 characters") @Pattern(
            regexp = "^[A-Za-z0-9]+(-[A-Za-z0-9]+)*$",
            message = "SKU can contain only letters, numbers, and single hyphens between sections"
    ) String getSku() {
        return sku;
    }

    public void setSku(@NotBlank(message = "SKU cannot be blank") @Size(max = 50, message = "SKU cannot exceed 50 characters") @Pattern(
            regexp = "^[A-Za-z0-9]+(-[A-Za-z0-9]+)*$",
            message = "SKU can contain only letters, numbers, and single hyphens between sections"
    ) String sku) {
        this.sku = sku;
    }

    public @NotBlank(message = "Product name can not be blank") @Size(min = 3, max = 50, message = "Product name must be between 3 and 50 characters.") String getProductName() {
        return productName;
    }

    public void setProductName(@NotBlank(message = "Product name can not be blank") @Size(min = 3, max = 50, message = "Product name must be between 3 and 50 characters.") String productName) {
        this.productName = productName;
    }

    public @NotNull(message = "Product active status cannot be null") Boolean getActive() {
        return isActive;
    }

    public void setActive(@NotNull(message = "Product active status cannot be null") Boolean active) {
        isActive = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Product (){}
}
