package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * JPA Entity for Account persistence.
 */
@Entity
@Table(name = "account")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_compte")
public abstract class AccountJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountNumber;
    private Double pay;
    private LocalDate openDate;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientJpaEntity client;

    public AccountJpaEntity() {
        this.openDate = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public Double getPay() { return pay; }
    public void setPay(Double pay) { this.pay = pay; }

    public LocalDate getOpenDate() { return openDate; }
    public void setOpenDate(LocalDate openDate) { this.openDate = openDate; }

    public ClientJpaEntity getClient() { return client; }
    public void setClient(ClientJpaEntity client) { this.client = client; }
}
