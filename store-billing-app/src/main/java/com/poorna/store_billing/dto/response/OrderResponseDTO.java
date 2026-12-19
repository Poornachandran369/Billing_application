package com.poorna.store_billing.dto.response;


import com.poorna.store_billing.model.Customer;
import com.poorna.store_billing.model.Order;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponseDTO {

    private Long id;
    private LocalDateTime timeOfOrder;
    private BigDecimal totalAmount;

    private Long customerId;
    private String customerName;

    private Long userId;
    private String employeeName;

    private List<OrderItemResponseDTO> orderItems;

    public static OrderResponseDTO toOrderResponseDTO(Order order) {

        OrderResponseDTO dto = new OrderResponseDTO();

        dto.setId(order.getId());
        dto.setTimeOfOrder(order.getTimeOfOrder());
        dto.setTotalAmount(order.getTotalAmount());

        //Customer details
        if (order.getCustomer() != null) {
            Customer customer = order.getCustomer();
            dto.setCustomerId(customer.getId());
            dto.setCustomerName(customer.getName());
        }
        //User details
        if (order.getUser() != null) {
            dto.setUserId(order.getUser().getId());
            dto.setEmployeeName(order.getUser().getName());
        }

        dto.setOrderItems(
                order.getOrderItem()
                .stream()
                .map(OrderItemResponseDTO :: toOrderItemResponseDTO)
                .toList()
        );

        return dto;
    }

    // getters and setters


    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<OrderItemResponseDTO> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemResponseDTO> orderItems) {
        this.orderItems = orderItems;
    }

    public LocalDateTime getTimeOfOrder() {
        return timeOfOrder;
    }

    public void setTimeOfOrder(LocalDateTime timeOfOrder) {
        this.timeOfOrder = timeOfOrder;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}