package com.netbankingapp.netbanking.controller;

import com.netbankingapp.netbanking.entity.Account;
import com.netbankingapp.netbanking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public Account create(@RequestBody Account acc) {
        return service.create(acc);
    }

    @PostMapping("/{id}/deposit")
    public void deposit(@PathVariable Long id, @RequestParam Double amount) {
        service.deposit(id, amount);
    }
}
