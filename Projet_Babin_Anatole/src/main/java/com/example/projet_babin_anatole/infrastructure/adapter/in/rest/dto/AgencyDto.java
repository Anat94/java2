package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto;

import java.time.LocalDate;

/**
 * DTO for Agency requests and responses.
 */
public class AgencyDto {
    
    private String identification;
    private LocalDate creationDate;
    private BossDto boss;

    public AgencyDto() {
    }

    // Getters and Setters
    public String getIdentification() {
        return identification;
    }

    public void setIdentification(String identification) {
        this.identification = identification;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public BossDto getBoss() {
        return boss;
    }

    public void setBoss(BossDto boss) {
        this.boss = boss;
    }
}
