package com.example.projet_babin_anatole.domain.model;

import java.time.LocalDate;

/**
 * Domain model representing a savings account (compte épargne).
 */
public class AccountEpargne extends Account {

    private Double remunerationRate;

    public AccountEpargne() {
        super();
        this.remunerationRate = 0.03;
    }

    public AccountEpargne(Long id, String accountNumber, Double balance, LocalDate openDate, Long clientId, Double remunerationRate) {
        super(id, accountNumber, balance, openDate, clientId);
        this.remunerationRate = remunerationRate;
    }

    @Override
    public boolean canDebit(Double amount) {
        return getBalance() >= amount;
    }

    @Override
    public String getAccountType() {
        return "EPARGNE";
    }

    public Double getRemunerationRate() {
        return remunerationRate;
    }

    public void setRemunerationRate(Double remunerationRate) {
        this.remunerationRate = remunerationRate;
    }

    /**
     * Calculate interest for the account.
     */
    public Double calculateInterest() {
        return getBalance() * remunerationRate;
    }
}
