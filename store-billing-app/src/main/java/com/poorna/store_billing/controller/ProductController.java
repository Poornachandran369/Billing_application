package com.poorna.store_billing.controller;

import com.poorna.store_billing.repository.ProductRepository;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController ( ProductRepository productRepository){
        this.productRepository = productRepository;
    }
}
