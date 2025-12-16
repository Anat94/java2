package com.example.projet_babin_anatole.domain.model;

import java.time.LocalDate;

/**
 * Domain model representing a current account (compte courant).
 */
public class AccountCourant extends Account {

    private Double overdraft;

    public AccountCourant() {
        super();
        this.overdraft = 1000.0;
    }

    public AccountCourant(Long id, String accountNumber, Double balance, LocalDate openDate, Long clientId, Double overdraft) {
        super(id, accountNumber, balance, openDate, clientId);
        this.overdraft = overdraft;
    }

    @Override
    public boolean canDebit(Double amount) {
        return (getBalance() + overdraft) >= amount;
    }

    @Override
    public String getAccountType() {
        return "COURANT";
    }

    public Double getOverdraft() {
        return overdraft;
    }

    public void setOverdraft(Double overdraft) {
        this.overdraft = overdraft;
    }
}
