package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto;

import java.time.LocalDate;

/**
 * DTO for Account responses.
 */
public class AccountResponse {
    
    private Long id;
    private String accountNumber;
    private Double balance;
    private LocalDate openDate;
    private Long clientId;
    private String accountType;
    private Double overdraft;        // For current accounts
    private Double remunerationRate; // For savings accounts

    public AccountResponse() {
    }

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

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Double getOverdraft() {
        return overdraft;
    }

    public void setOverdraft(Double overdraft) {
        this.overdraft = overdraft;
    }

    public Double getRemunerationRate() {
        return remunerationRate;
    }

    public void setRemunerationRate(Double remunerationRate) {
        this.remunerationRate = remunerationRate;
    }
}
