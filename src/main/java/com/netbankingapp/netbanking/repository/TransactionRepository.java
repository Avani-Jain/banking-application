package com.netbankingapp.netbanking.repository;

import com.netbankingapp.netbanking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
