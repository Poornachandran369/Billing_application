package com.poorna.store_billing.controller;

import com.poorna.store_billing.model.Account;
import com.poorna.store_billing.service.AccountService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    private final AccountService accountService;

    public AccountController (AccountService accountService) {
        this.accountService = accountService;
    }

}
