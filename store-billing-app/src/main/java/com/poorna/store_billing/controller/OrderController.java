package com.poorna.store_billing.controller;

import com.poorna.store_billing.model.Order;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final Order order;

    OrderController (Order order){
        this.order = order;
    }
}
