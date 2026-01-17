package com.netbankingapp.netbanking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
public class Transaction {
    @Id
    @GeneratedValue
    private Long id;

    private Double amount;
    private String type; // DEPOSIT, WITHDRAW

    private LocalDateTime transactionDate;

    @ManyToOne
    private Account account;

}
