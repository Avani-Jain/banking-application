package com.netbankingapp.netbanking.service;

import com.netbankingapp.netbanking.entity.Account;
import com.netbankingapp.netbanking.entity.Transaction;
import com.netbankingapp.netbanking.repository.AccountRepository;
import com.netbankingapp.netbanking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    @Autowired
    private AccountRepository accountRepo;

    public Transaction transact(Long accountId, Double amount, String type) {

        Account acc = accountRepo.findById(accountId).orElseThrow();

        if (type.equals("WITHDRAW") && acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        if (type.equals("WITHDRAW")) {
            acc.setBalance(acc.getBalance() - amount);
        } else {
            acc.setBalance(acc.getBalance() + amount);
        }

        Transaction t = new Transaction();
        t.setAmount(amount);
        t.setType(type);
        t.setAccount(acc);
        t.setTransactionDate(LocalDateTime.now());

        accountRepo.save(acc);
        return repo.save(t);
    }
}
