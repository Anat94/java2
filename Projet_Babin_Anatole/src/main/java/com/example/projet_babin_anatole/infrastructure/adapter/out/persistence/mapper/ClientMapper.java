package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper;

import com.example.projet_babin_anatole.domain.model.Client;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AdvisorJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.AdvisorJpaRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Mapper for Client domain <-> JPA entity conversion.
 */
@Component
public class ClientMapper {

    private final AdvisorJpaRepository advisorJpaRepository;

    public ClientMapper(AdvisorJpaRepository advisorJpaRepository) {
        this.advisorJpaRepository = advisorJpaRepository;
    }

    public Client toDomain(ClientJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        Client client = new Client();
        client.setId(entity.getId());
        client.setName(entity.getName());
        client.setSurname(entity.getSurname());
        client.setAddress(entity.getAddress());
        client.setPostalCode(entity.getCodePostal());
        client.setCity(entity.getVille());
        client.setPhone(entity.getTelephone());
        client.setAdvisorId(entity.getAdvisor() != null ? entity.getAdvisor().getId() : null);

        if (entity.getAccounts() != null) {
            client.setAccountIds(entity.getAccounts().stream()
                    .map(a -> a.getId())
                    .collect(Collectors.toList()));
        } else {
            client.setAccountIds(new ArrayList<>());
        }

        if (entity.getCartesBancaires() != null) {
            client.setBankCardIds(entity.getCartesBancaires().stream()
                    .map(c -> c.getId())
                    .collect(Collectors.toList()));
        } else {
            client.setBankCardIds(new ArrayList<>());
        }

        return client;
    }

    public ClientJpaEntity toEntity(Client domain) {
        if (domain == null) {
            return null;
        }

        ClientJpaEntity entity = new ClientJpaEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setSurname(domain.getSurname());
        entity.setAddress(domain.getAddress());
        entity.setCodePostal(domain.getPostalCode());
        entity.setVille(domain.getCity());
        entity.setTelephone(domain.getPhone());

        if (domain.getAdvisorId() != null) {
            AdvisorJpaEntity advisor = advisorJpaRepository.findById(domain.getAdvisorId()).orElse(null);
            entity.setAdvisor(advisor);
        }

        return entity;
    }
}
