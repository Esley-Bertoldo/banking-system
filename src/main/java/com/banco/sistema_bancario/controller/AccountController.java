package com.banco.sistema_bancario.controller;

import com.banco.sistema_bancario.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("Accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;
}
