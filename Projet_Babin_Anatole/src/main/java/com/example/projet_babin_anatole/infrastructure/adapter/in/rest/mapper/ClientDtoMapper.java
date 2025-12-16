package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper;

import com.example.projet_babin_anatole.domain.model.Client;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.ClientDto;
import org.springframework.stereotype.Component;

/**
 * Mapper for Client domain <-> DTO conversion.
 */
@Component
public class ClientDtoMapper {

    public ClientDto toDto(Client domain) {
        if (domain == null) {
            return null;
        }

        ClientDto dto = new ClientDto();
        dto.setId(domain.getId());
        dto.setName(domain.getName());
        dto.setSurname(domain.getSurname());
        dto.setAddress(domain.getAddress());
        dto.setPostalCode(domain.getPostalCode());
        dto.setCity(domain.getCity());
        dto.setPhone(domain.getPhone());
        dto.setAdvisorId(domain.getAdvisorId());

        return dto;
    }

    public Client toDomain(ClientDto dto) {
        if (dto == null) {
            return null;
        }

        Client domain = new Client();
        domain.setId(dto.getId());
        domain.setName(dto.getName());
        domain.setSurname(dto.getSurname());
        domain.setAddress(dto.getAddress());
        domain.setPostalCode(dto.getPostalCode());
        domain.setCity(dto.getCity());
        domain.setPhone(dto.getPhone());
        domain.setAdvisorId(dto.getAdvisorId());

        return domain;
    }
}
