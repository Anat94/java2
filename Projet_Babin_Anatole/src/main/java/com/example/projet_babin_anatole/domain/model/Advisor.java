package com.example.projet_babin_anatole.domain.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Domain model representing a bank advisor.
 */
public class Advisor {

    private static final int MAX_CLIENTS = 10;

    private Long id;
    private String name;
    private String surname;
    private String agencyId;
    private List<Long> clientIds;
    private Double defaultInterestRate;

    public Advisor() {
        this.clientIds = new ArrayList<>();
    }

    public Advisor(Long id, String name, String surname, String agencyId, Double defaultInterestRate) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.agencyId = agencyId;
        this.defaultInterestRate = defaultInterestRate;
        this.clientIds = new ArrayList<>();
    }

    // Business logic
    public boolean canAcceptNewClient() {
        return clientIds == null || clientIds.size() < MAX_CLIENTS;
    }

    public void addClient(Long clientId) {
        if (!canAcceptNewClient()) {
            throw new IllegalStateException("Advisor already has maximum number of clients (" + MAX_CLIENTS + ")");
        }
        if (clientIds == null) {
            clientIds = new ArrayList<>();
        }
        clientIds.add(clientId);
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

    public List<Long> getClientIds() {
        return clientIds;
    }

    public void setClientIds(List<Long> clientIds) {
        this.clientIds = clientIds;
    }

    public Double getDefaultInterestRate() {
        return defaultInterestRate;
    }

    public void setDefaultInterestRate(Double defaultInterestRate) {
        this.defaultInterestRate = defaultInterestRate;
    }
}
