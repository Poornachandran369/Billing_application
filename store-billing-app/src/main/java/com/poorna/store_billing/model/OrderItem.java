package com.poorna.store_billing.model;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long Id;

    private BigDecimal unitPrice;

    private BigDecimal subTotal;

    @ManyToOne
    private Product product;

    @ManyToOne
    private Order order;

    //-----getters and setters------

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public Product getProducts() {
        return product;
    }

    public void setProducts(Product products) {
        this.product = products;
    }

    public Long getOrderItemId() {
        return Id;
    }
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setOrderItemId(Long orderItemId) {
        this.Id = orderItemId;
    }

    public OrderItem (){}
}
