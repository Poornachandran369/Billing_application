package com.poorna.store_billing.dto.request;

import com.poorna.store_billing.model.Product;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductRequestDTO {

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
    @Size(max = 50, message = "SKU cannot exceed 50 characters")
    @Pattern(
            regexp = "^[A-Za-z0-9]+(-[A-Za-z0-9]+)*$",
            message = "SKU can contain only letters, numbers, and single hyphens between sections"
    )
    private String sku;

    @Size(max = 250, message = "Description cannot exceed 250 characters")
    private String description;

    public Product toProduct() {
        Product product = new Product();

        product.setProductName(this.productName);
        product.setUnitPrice(this.unitPrice);
        product.setStockQuantity(this.stockQuantity);
        product.setSku(this.sku);
        product.setDescription(this.description);

        return product;
    }

    //getters and setters

    public String getDescription() {
        return description;
    }

    public void setDescription (String description) {
        this.description = description;
    }

    public  String getProductName() {
        return productName;
    }

    public void setProductName (String productName) {
        this.productName = productName;
    }



    public String getSku() {
        return sku;
    }

    public void setSku( String sku) {
        this.sku = sku;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity( Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice (BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public ProductRequestDTO(){}
}
