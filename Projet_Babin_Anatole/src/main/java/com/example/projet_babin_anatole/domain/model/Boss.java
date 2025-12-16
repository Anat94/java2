package com.example.projet_babin_anatole.domain.model;

/**
 * Domain model representing an agency boss.
 */
public class Boss {

    private Long id;
    private String name;
    private String surname;
    private String agencyId;

    public Boss() {
    }

    public Boss(Long id, String name, String surname, String agencyId) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.agencyId = agencyId;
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
}
