package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

/**
 * JPA Entity for Agency persistence.
 */
@Entity
@Table(name = "agency")
public class AgencyJpaEntity {

    @Id
    @Column(length = 5)
    private String identification;

    private LocalDate dateCreation;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "boss_id")
    private BossJpaEntity boss;

    @OneToMany(mappedBy = "agency")
    private List<AdvisorJpaEntity> conseillers;

    public AgencyJpaEntity() {
        this.dateCreation = LocalDate.now();
    }

    // Getters and Setters
    public String getIdentification() { return identification; }
    public void setIdentification(String identification) { this.identification = identification; }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }

    public BossJpaEntity getBoss() { return boss; }
    public void setBoss(BossJpaEntity boss) { this.boss = boss; }

    public List<AdvisorJpaEntity> getConseillers() { return conseillers; }
    public void setConseillers(List<AdvisorJpaEntity> conseillers) { this.conseillers = conseillers; }
}
