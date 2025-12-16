package com.example.projet_babin_anatole.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Domain model representing a bank agency.
 */
public class Agency {

    private String identification;
    private LocalDate creationDate;
    private Boss boss;
    private List<Long> advisorIds;

    public Agency() {
        this.creationDate = LocalDate.now();
        this.advisorIds = new ArrayList<>();
    }

    public Agency(String identification, LocalDate creationDate, Boss boss) {
        this.identification = identification;
        this.creationDate = creationDate;
        this.boss = boss;
        this.advisorIds = new ArrayList<>();
    }

    // Business logic
    public boolean isValidIdentification() {
        return identification != null && identification.length() == 5;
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

    public Boss getBoss() {
        return boss;
    }

    public void setBoss(Boss boss) {
        this.boss = boss;
    }

    public List<Long> getAdvisorIds() {
        return advisorIds;
    }

    public void setAdvisorIds(List<Long> advisorIds) {
        this.advisorIds = advisorIds;
    }
}
