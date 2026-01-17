package com.netbankingapp.netbanking.service;

import com.netbankingapp.netbanking.entity.Account;
import com.netbankingapp.netbanking.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repo;

    public Account create(Account account) {
        account.setBalance(0.0);
        return repo.save(account);
    }

    public Account get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void deposit(Long id, Double amount) {
        Account acc = get(id);
        acc.setBalance(acc.getBalance() + amount);
        repo.save(acc);
    }
}
