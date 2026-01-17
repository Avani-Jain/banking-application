package com.netbankingapp.netbanking.controller;

import com.netbankingapp.netbanking.entity.Transaction;
import com.netbankingapp.netbanking.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping
    public Transaction transact(
            @RequestParam Long accountId,
            @RequestParam Double amount,
            @RequestParam String type) {

        return service.transact(accountId, amount, type);
    }
}
