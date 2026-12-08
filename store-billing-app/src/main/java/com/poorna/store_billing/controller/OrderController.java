package com.poorna.store_billing.controller;

import com.poorna.store_billing.model.Order;
import com.poorna.store_billing.repository.OrderRepository;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderRepository orderRepository;

    OrderController (OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }
}
