package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper;

import com.example.projet_babin_anatole.domain.model.Account;
import com.example.projet_babin_anatole.domain.model.AccountCourant;
import com.example.projet_babin_anatole.domain.model.AccountEpargne;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AccountCourantJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AccountEpargneJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AccountJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.ClientJpaRepository;
import org.springframework.stereotype.Component;

/**
 * Mapper for Account domain <-> JPA entity conversion.
 */
@Component
public class AccountMapper {

    private final ClientJpaRepository clientJpaRepository;

    public AccountMapper(ClientJpaRepository clientJpaRepository) {
        this.clientJpaRepository = clientJpaRepository;
    }

    public Account toDomain(AccountJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        if (entity instanceof AccountCourantJpaEntity courantEntity) {
            AccountCourant account = new AccountCourant();
            account.setId(courantEntity.getId());
            account.setAccountNumber(courantEntity.getAccountNumber());
            account.setBalance(courantEntity.getPay());
            account.setOpenDate(courantEntity.getOpenDate());
            account.setClientId(courantEntity.getClient() != null ? courantEntity.getClient().getId() : null);
            account.setOverdraft(courantEntity.getOverdraft());
            return account;
        } else if (entity instanceof AccountEpargneJpaEntity epargneEntity) {
            AccountEpargne account = new AccountEpargne();
            account.setId(epargneEntity.getId());
            account.setAccountNumber(epargneEntity.getAccountNumber());
            account.setBalance(epargneEntity.getPay());
            account.setOpenDate(epargneEntity.getOpenDate());
            account.setClientId(epargneEntity.getClient() != null ? epargneEntity.getClient().getId() : null);
            account.setRemunerationRate(epargneEntity.getRemunerationRate());
            return account;
        }

        throw new IllegalArgumentException("Unknown account type: " + entity.getClass());
    }

    public AccountJpaEntity toEntity(Account domain) {
        if (domain == null) {
            return null;
        }

        ClientJpaEntity client = null;
        if (domain.getClientId() != null) {
            client = clientJpaRepository.findById(domain.getClientId()).orElse(null);
        }

        if (domain instanceof AccountCourant courant) {
            AccountCourantJpaEntity entity = new AccountCourantJpaEntity();
            entity.setId(courant.getId());
            entity.setAccountNumber(courant.getAccountNumber());
            entity.setPay(courant.getBalance());
            entity.setOpenDate(courant.getOpenDate());
            entity.setClient(client);
            entity.setOverdraft(courant.getOverdraft());
            return entity;
        } else if (domain instanceof AccountEpargne epargne) {
            AccountEpargneJpaEntity entity = new AccountEpargneJpaEntity();
            entity.setId(epargne.getId());
            entity.setAccountNumber(epargne.getAccountNumber());
            entity.setPay(epargne.getBalance());
            entity.setOpenDate(epargne.getOpenDate());
            entity.setClient(client);
            entity.setRemunerationRate(epargne.getRemunerationRate());
            return entity;
        }

        throw new IllegalArgumentException("Unknown account type: " + domain.getClass());
    }
}
