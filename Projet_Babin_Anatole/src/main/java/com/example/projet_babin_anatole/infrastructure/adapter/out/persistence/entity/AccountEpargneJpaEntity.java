package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * JPA Entity for Savings Account persistence.
 */
@Entity
@DiscriminatorValue("EPARGNE")
public class AccountEpargneJpaEntity extends AccountJpaEntity {

    private Double remunerationRate;

    public AccountEpargneJpaEntity() {
        super();
        this.remunerationRate = 0.03;
    }

    public Double getRemunerationRate() { return remunerationRate; }
    public void setRemunerationRate(Double remunerationRate) { this.remunerationRate = remunerationRate; }
}
