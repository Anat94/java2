package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper;

import com.example.projet_babin_anatole.domain.model.Agency;
import com.example.projet_babin_anatole.domain.model.Boss;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AgencyJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.BossJpaEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Mapper for Agency domain <-> JPA entity conversion.
 */
@Component
public class AgencyMapper {

    public Agency toDomain(AgencyJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        Agency agency = new Agency();
        agency.setIdentification(entity.getIdentification());
        agency.setCreationDate(entity.getDateCreation());

        if (entity.getBoss() != null) {
            Boss boss = new Boss();
            boss.setId(entity.getBoss().getId());
            boss.setName(entity.getBoss().getName());
            boss.setSurname(entity.getBoss().getSurname());
            boss.setAgencyId(entity.getIdentification());
            agency.setBoss(boss);
        }

        if (entity.getConseillers() != null) {
            agency.setAdvisorIds(entity.getConseillers().stream()
                    .map(a -> a.getId())
                    .collect(Collectors.toList()));
        } else {
            agency.setAdvisorIds(new ArrayList<>());
        }

        return agency;
    }

    public AgencyJpaEntity toEntity(Agency domain) {
        if (domain == null) {
            return null;
        }

        AgencyJpaEntity entity = new AgencyJpaEntity();
        entity.setIdentification(domain.getIdentification());
        entity.setDateCreation(domain.getCreationDate());

        if (domain.getBoss() != null) {
            BossJpaEntity bossEntity = new BossJpaEntity();
            bossEntity.setId(domain.getBoss().getId());
            bossEntity.setName(domain.getBoss().getName());
            bossEntity.setSurname(domain.getBoss().getSurname());
            entity.setBoss(bossEntity);
        }

        return entity;
    }
}
