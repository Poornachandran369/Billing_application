package com.poorna.store_billing.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;


@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String productName;

    @Min(value = 0, message = "Price can't be negative.")
    private BigDecimal unitPrice;

    public @Min(value = 0, message = "Price can't be negative.") BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(@Min(value = 0, message = "Price can't be negative.") BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public @NotNull String getProductName() {
        return productName;
    }

    public void setProductName(@NotNull String productName) {
        this.productName = productName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public Product (){}
}
