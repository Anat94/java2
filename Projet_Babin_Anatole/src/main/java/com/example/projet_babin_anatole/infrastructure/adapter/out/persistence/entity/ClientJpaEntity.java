package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import java.util.List;

/**
 * JPA Entity for Client persistence.
 */
@Entity
@Table(name = "client")
public class ClientJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private String address;
    private String codePostal;
    private String ville;
    private String telephone;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<AccountJpaEntity> accounts;

    @ManyToOne
    @JoinColumn(name = "conseiller_id")
    private AdvisorJpaEntity advisor;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<BankCardJpaEntity> cartesBancaires;

    public ClientJpaEntity() {
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCodePostal() { return codePostal; }
    public void setCodePostal(String codePostal) { this.codePostal = codePostal; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public List<AccountJpaEntity> getAccounts() { return accounts; }
    public void setAccounts(List<AccountJpaEntity> accounts) { this.accounts = accounts; }

    public AdvisorJpaEntity getAdvisor() { return advisor; }
    public void setAdvisor(AdvisorJpaEntity advisor) { this.advisor = advisor; }

    public List<BankCardJpaEntity> getCartesBancaires() { return cartesBancaires; }
    public void setCartesBancaires(List<BankCardJpaEntity> cartesBancaires) { this.cartesBancaires = cartesBancaires; }
}
