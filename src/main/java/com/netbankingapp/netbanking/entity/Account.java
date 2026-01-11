package com.netbankingapp.netbanking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Account {
    @Id
    @GeneratedValue
    private long id;
    private String accountNumber;
    private Double balance;

    @ManyToOne
    private User user;
}
