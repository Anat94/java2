package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper;

import com.example.projet_babin_anatole.domain.model.Advisor;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.AdvisorDto;
import org.springframework.stereotype.Component;

/**
 * Mapper for Advisor domain <-> DTO conversion.
 */
@Component
public class AdvisorDtoMapper {

    public AdvisorDto toDto(Advisor domain) {
        if (domain == null) {
            return null;
        }

        AdvisorDto dto = new AdvisorDto();
        dto.setId(domain.getId());
        dto.setName(domain.getName());
        dto.setSurname(domain.getSurname());
        dto.setAgencyId(domain.getAgencyId());
        dto.setDefaultInterestRate(domain.getDefaultInterestRate());

        return dto;
    }

    public Advisor toDomain(AdvisorDto dto) {
        if (dto == null) {
            return null;
        }

        Advisor domain = new Advisor();
        domain.setId(dto.getId());
        domain.setName(dto.getName());
        domain.setSurname(dto.getSurname());
        domain.setAgencyId(dto.getAgencyId());
        domain.setDefaultInterestRate(dto.getDefaultInterestRate());

        return domain;
    }
}
