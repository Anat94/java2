package com.example.projet_babin_anatole.infrastructure.adapter.out.persistence;

import com.example.projet_babin_anatole.domain.model.BankCard;
import com.example.projet_babin_anatole.domain.port.out.BankCardRepositoryPort;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.entity.BankCardJpaEntity;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.mapper.BankCardMapper;
import com.example.projet_babin_anatole.infrastructure.adapter.out.persistence.repository.BankCardJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence adapter implementing BankCardRepositoryPort.
 */
@Component
public class BankCardPersistenceAdapter implements BankCardRepositoryPort {

    private final BankCardJpaRepository bankCardJpaRepository;
    private final BankCardMapper bankCardMapper;

    public BankCardPersistenceAdapter(BankCardJpaRepository bankCardJpaRepository, 
                                     BankCardMapper bankCardMapper) {
        this.bankCardJpaRepository = bankCardJpaRepository;
        this.bankCardMapper = bankCardMapper;
    }

    @Override
    public BankCard save(BankCard bankCard) {
        BankCardJpaEntity entity = bankCardMapper.toEntity(bankCard);
        BankCardJpaEntity savedEntity = bankCardJpaRepository.save(entity);
        return bankCardMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<BankCard> findById(Long id) {
        return bankCardJpaRepository.findById(id)
                .map(bankCardMapper::toDomain);
    }

    @Override
    public List<BankCard> findAll() {
        return bankCardJpaRepository.findAll().stream()
                .map(bankCardMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<BankCard> findByClientId(Long clientId) {
        return bankCardJpaRepository.findByClientId(clientId).stream()
                .map(bankCardMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        bankCardJpaRepository.deleteById(id);
    }
}
