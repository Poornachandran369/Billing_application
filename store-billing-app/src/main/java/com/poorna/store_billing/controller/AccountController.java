package com.poorna.store_billing.controller;

import com.poorna.store_billing.model.Account;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    private final Account account;

    public AccountController (Account account) {
        this.account = account;
    }


}
