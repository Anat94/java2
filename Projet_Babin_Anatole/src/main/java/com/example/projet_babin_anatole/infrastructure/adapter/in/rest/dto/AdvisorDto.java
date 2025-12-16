package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto;

/**
 * DTO for Advisor requests and responses.
 */
public class AdvisorDto {
    
    private Long id;
    private String name;
    private String surname;
    private String agencyId;
    private Double defaultInterestRate;

    public AdvisorDto() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getAgencyId() {
        return agencyId;
    }

    public void setAgencyId(String agencyId) {
        this.agencyId = agencyId;
    }

    public Double getDefaultInterestRate() {
        return defaultInterestRate;
    }

    public void setDefaultInterestRate(Double defaultInterestRate) {
        this.defaultInterestRate = defaultInterestRate;
    }
}
