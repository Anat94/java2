package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;

/**
 * JPA Entity for BankCard persistence.
 */
@Entity
@Table(name = "bank_card")
public class BankCardJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroCarte;

    @Enumerated(EnumType.STRING)
    private CardTypeJpa cardType;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientJpaEntity client;

    public BankCardJpaEntity() {
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroCarte() { return numeroCarte; }
    public void setNumeroCarte(String numeroCarte) { this.numeroCarte = numeroCarte; }

    public CardTypeJpa getCardType() { return cardType; }
    public void setCardType(CardTypeJpa cardType) { this.cardType = cardType; }

    public ClientJpaEntity getClient() { return client; }
    public void setClient(ClientJpaEntity client) { this.client = client; }
}
