package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper;

import com.example.projet_babin_anatole.domain.model.Agency;
import com.example.projet_babin_anatole.domain.model.Boss;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.AgencyDto;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.BossDto;
import org.springframework.stereotype.Component;

/**
 * Mapper for Agency domain <-> DTO conversion.
 */
@Component
public class AgencyDtoMapper {

    public AgencyDto toDto(Agency domain) {
        if (domain == null) {
            return null;
        }

        AgencyDto dto = new AgencyDto();
        dto.setIdentification(domain.getIdentification());
        dto.setCreationDate(domain.getCreationDate());

        if (domain.getBoss() != null) {
            BossDto bossDto = new BossDto();
            bossDto.setId(domain.getBoss().getId());
            bossDto.setName(domain.getBoss().getName());
            bossDto.setSurname(domain.getBoss().getSurname());
            dto.setBoss(bossDto);
        }

        return dto;
    }

    public Agency toDomain(AgencyDto dto) {
        if (dto == null) {
            return null;
        }

        Agency domain = new Agency();
        domain.setIdentification(dto.getIdentification());
        domain.setCreationDate(dto.getCreationDate());

        if (dto.getBoss() != null) {
            Boss boss = new Boss();
            boss.setId(dto.getBoss().getId());
            boss.setName(dto.getBoss().getName());
            boss.setSurname(dto.getBoss().getSurname());
            domain.setBoss(boss);
        }

        return domain;
    }
}
