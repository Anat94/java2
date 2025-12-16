package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence;

import com.example.projet_babin_anatole.domain.model.Account;
import com.example.projet_babin_anatole.domain.port.out.AccountRepositoryPort;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.AccountJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper.AccountMapper;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.AccountJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence adapter implementing AccountRepositoryPort.
 * This adapter bridges the domain and infrastructure layers.
 */
@Component
public class AccountPersistenceAdapter implements AccountRepositoryPort {

    private final AccountJpaRepository accountJpaRepository;
    private final AccountMapper accountMapper;

    public AccountPersistenceAdapter(AccountJpaRepository accountJpaRepository, 
                                    AccountMapper accountMapper) {
        this.accountJpaRepository = accountJpaRepository;
        this.accountMapper = accountMapper;
    }

    @Override
    public Account save(Account account) {
        AccountJpaEntity entity = accountMapper.toEntity(account);
        AccountJpaEntity savedEntity = accountJpaRepository.save(entity);
        return accountMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Account> findById(Long id) {
        return accountJpaRepository.findById(id)
                .map(accountMapper::toDomain);
    }

    @Override
    public List<Account> findAll() {
        return accountJpaRepository.findAll().stream()
                .map(accountMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> findByClientId(Long clientId) {
        return accountJpaRepository.findByClientId(clientId).stream()
                .map(accountMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        accountJpaRepository.deleteById(id);
    }
}
