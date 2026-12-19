package com.poorna.store_billing.service;

import com.poorna.store_billing.model.OrderItem;
import com.poorna.store_billing.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService (OrderItemRepository orderItemRepository){
        this.orderItemRepository = orderItemRepository;
    }


}
