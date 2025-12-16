package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper;

import com.example.projet_babin_anatole.domain.model.Advisor;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AdvisorJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AgencyJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.AgencyJpaRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Mapper for Advisor domain <-> JPA entity conversion.
 */
@Component
public class AdvisorMapper {

    private final AgencyJpaRepository agencyJpaRepository;

    public AdvisorMapper(AgencyJpaRepository agencyJpaRepository) {
        this.agencyJpaRepository = agencyJpaRepository;
    }

    public Advisor toDomain(AdvisorJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        Advisor advisor = new Advisor();
        advisor.setId(entity.getId());
        advisor.setName(entity.getName());
        advisor.setSurname(entity.getSurname());
        advisor.setAgencyId(entity.getAgency() != null ? entity.getAgency().getIdentification() : null);
        advisor.setDefaultInterestRate(entity.getTauxInteretDefaut());

        if (entity.getClients() != null) {
            advisor.setClientIds(entity.getClients().stream()
                    .map(c -> c.getId())
                    .collect(Collectors.toList()));
        } else {
            advisor.setClientIds(new ArrayList<>());
        }

        return advisor;
    }

    public AdvisorJpaEntity toEntity(Advisor domain) {
        if (domain == null) {
            return null;
        }

        AdvisorJpaEntity entity = new AdvisorJpaEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setSurname(domain.getSurname());
        entity.setTauxInteretDefaut(domain.getDefaultInterestRate());

        if (domain.getAgencyId() != null) {
            AgencyJpaEntity agency = agencyJpaRepository.findById(domain.getAgencyId()).orElse(null);
            entity.setAgency(agency);
        }

        return entity;
    }
}
