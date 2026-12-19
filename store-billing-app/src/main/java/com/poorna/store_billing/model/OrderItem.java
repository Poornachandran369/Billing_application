package com.poorna.store_billing.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @NotNull
    @Min(value = 1, message = "Quantity can not be less than one")
    private Integer quantity;

    private BigDecimal unitPrice;//should be set automatically

    @NotNull
    private BigDecimal subTotal;//should be calculated automatically

    @PrePersist
    @PreUpdate
    public void calculateSubTotal() {
        if(quantity == null || unitPrice == null){
            throw new RuntimeException("Quantity and unit price are required");
        }
        setSubTotal(unitPrice.multiply(BigDecimal.valueOf(quantity)));
    }

    //-----getters and setters------

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        if(product == null){
            throw new IllegalArgumentException("Product cannot be null");
        }
        this.product = product;
        this.unitPrice = product.getUnitPrice();
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public OrderItem (){}
}
