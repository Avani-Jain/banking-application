package com.netbankingapp.netbanking.repository;

import com.netbankingapp.netbanking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    @Query("""
        SELECT t FROM Transaction t
        WHERE t.transactionDate BETWEEN :start AND :end
    """)
    List<Transaction> findMonthly(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    @Query("SELECT t FROM Transaction t WHERE t.amount >= :amount")
    List<Transaction> findHighValue(@Param("amount") Double amount);
}
