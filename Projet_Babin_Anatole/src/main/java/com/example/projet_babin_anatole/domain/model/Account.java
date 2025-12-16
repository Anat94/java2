package com.example.projet_babin_anatole.domain.model;

import java.time.LocalDate;

/**
 * Domain model representing a bank account.
 * This is a pure domain object without any infrastructure concerns.
 */
public abstract class Account {

    private Long id;
    private String accountNumber;
    private Double balance;
    private LocalDate openDate;
    private Long clientId;

    public Account() {
        this.openDate = LocalDate.now();
    }

    public Account(Long id, String accountNumber, Double balance, LocalDate openDate, Long clientId) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.openDate = openDate;
        this.clientId = clientId;
    }

    // Domain business logic
    public void credit(Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.balance += amount;
    }

    public void debit(Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (!canDebit(amount)) {
            throw new IllegalStateException("Insufficient balance for debit");
        }
        this.balance -= amount;
    }

    public abstract boolean canDebit(Double amount);

    public abstract String getAccountType();

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public LocalDate getOpenDate() {
        return openDate;
    }

    public void setOpenDate(LocalDate openDate) {
        this.openDate = openDate;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}
