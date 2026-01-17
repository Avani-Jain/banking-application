package com.netbankingapp.netbanking.service;

import com.netbankingapp.netbanking.entity.Transaction;
import com.netbankingapp.netbanking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private TransactionRepository repo;

    public List<Transaction> monthly(int year, int month) {

        LocalDateTime start =
                LocalDate.of(year, month, 1).atStartOfDay();

        LocalDateTime end =
                start.plusMonths(1).minusSeconds(1);

        return repo.findMonthly(start, end);
    }

    public List<Transaction> highValue() {
        return repo.findHighValue(100000.0);
    }
}
