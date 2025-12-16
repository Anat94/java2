package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * JPA Entity for Current Account persistence.
 */
@Entity
@DiscriminatorValue("COURANT")
public class AccountCourantJpaEntity extends AccountJpaEntity {

    private Double overdraft;

    public AccountCourantJpaEntity() {
        super();
        this.overdraft = 1000.0;
    }

    public Double getOverdraft() { return overdraft; }
    public void setOverdraft(Double overdraft) { this.overdraft = overdraft; }
}
