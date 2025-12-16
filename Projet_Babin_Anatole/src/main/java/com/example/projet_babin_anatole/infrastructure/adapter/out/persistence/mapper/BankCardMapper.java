package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper;

import com.example.projet_babin_anatole.domain.model.BankCard;
import com.example.projet_babin_anatole.domain.model.CardType;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.BankCardJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.CardTypeJpa;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.ClientJpaRepository;
import org.springframework.stereotype.Component;

/**
 * Mapper for BankCard domain <-> JPA entity conversion.
 */
@Component
public class BankCardMapper {

    private final ClientJpaRepository clientJpaRepository;

    public BankCardMapper(ClientJpaRepository clientJpaRepository) {
        this.clientJpaRepository = clientJpaRepository;
    }

    public BankCard toDomain(BankCardJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        BankCard card = new BankCard();
        card.setId(entity.getId());
        card.setCardNumber(entity.getNumeroCarte());
        card.setCardType(mapCardTypeToDomain(entity.getCardType()));
        card.setClientId(entity.getClient() != null ? entity.getClient().getId() : null);

        return card;
    }

    public BankCardJpaEntity toEntity(BankCard domain) {
        if (domain == null) {
            return null;
        }

        BankCardJpaEntity entity = new BankCardJpaEntity();
        entity.setId(domain.getId());
        entity.setNumeroCarte(domain.getCardNumber());
        entity.setCardType(mapCardTypeToJpa(domain.getCardType()));

        if (domain.getClientId() != null) {
            ClientJpaEntity client = clientJpaRepository.findById(domain.getClientId()).orElse(null);
            entity.setClient(client);
        }

        return entity;
    }

    private CardType mapCardTypeToDomain(CardTypeJpa jpaType) {
        if (jpaType == null) return null;
        return switch (jpaType) {
            case VISA_ELECTRON -> CardType.VISA_ELECTRON;
            case VISA_PREMIER -> CardType.VISA_PREMIER;
        };
    }

    private CardTypeJpa mapCardTypeToJpa(CardType domainType) {
        if (domainType == null) return null;
        return switch (domainType) {
            case VISA_ELECTRON -> CardTypeJpa.VISA_ELECTRON;
            case VISA_PREMIER -> CardTypeJpa.VISA_PREMIER;
        };
    }
}
