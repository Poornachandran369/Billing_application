package com.poorna.store_billing.dto.request;
import com.poorna.store_billing.dto.response.OrderItemResponseDTO;
import com.poorna.store_billing.model.Order;
import com.poorna.store_billing.model.OrderItem;
import com.poorna.store_billing.model.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class OrderItemRequestDTO {

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotNull(message = "Order ID is required")
    private Long orderId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least one")
    private Integer quantity;

    public static OrderItem toOrderItem(
                OrderItemRequestDTO dto,
                Order order,
                Product product
                ){
        OrderItem orderItem = new OrderItem();

        orderItem.setProduct(product);
        orderItem.setOrder(order);
        orderItem.setQuantity(dto.getQuantity());

        return orderItem;
    }

    //getters and setters

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}