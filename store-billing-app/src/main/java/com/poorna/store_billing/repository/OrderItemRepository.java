package com.poorna.store_billing.repository;

import com.poorna.store_billing.model.Order;
import com.poorna.store_billing.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
