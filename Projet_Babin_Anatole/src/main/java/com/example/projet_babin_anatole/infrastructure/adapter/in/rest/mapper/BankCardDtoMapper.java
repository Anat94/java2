package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.mapper;

import com.example.projet_babin_anatole.domain.model.BankCard;
import com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto.BankCardDto;
import org.springframework.stereotype.Component;

/**
 * Mapper for BankCard domain <-> DTO conversion.
 */
@Component
public class BankCardDtoMapper {

    public BankCardDto toDto(BankCard domain) {
        if (domain == null) {
            return null;
        }

        BankCardDto dto = new BankCardDto();
        dto.setId(domain.getId());
        dto.setCardNumber(domain.getCardNumber());
        dto.setCardType(domain.getCardType() != null ? domain.getCardType().name() : null);
        dto.setClientId(domain.getClientId());

        return dto;
    }
}
