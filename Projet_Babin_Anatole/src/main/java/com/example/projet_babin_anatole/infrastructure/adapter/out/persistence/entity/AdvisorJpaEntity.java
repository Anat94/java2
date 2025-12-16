package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * JPA Entity for Advisor persistence.
 */
@Entity
@Table(name = "advisor")
public class AdvisorJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;

    @ManyToOne
    @JoinColumn(name = "agency_id")
    private AgencyJpaEntity agency;

    @OneToMany(mappedBy = "advisor")
    private List<ClientJpaEntity> clients;

    private Double tauxInteretDefaut;

    public AdvisorJpaEntity() {
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public AgencyJpaEntity getAgency() { return agency; }
    public void setAgency(AgencyJpaEntity agency) { this.agency = agency; }

    public List<ClientJpaEntity> getClients() { return clients; }
    public void setClients(List<ClientJpaEntity> clients) { this.clients = clients; }

    public Double getTauxInteretDefaut() { return tauxInteretDefaut; }
    public void setTauxInteretDefaut(Double tauxInteretDefaut) { this.tauxInteretDefaut = tauxInteretDefaut; }
}
