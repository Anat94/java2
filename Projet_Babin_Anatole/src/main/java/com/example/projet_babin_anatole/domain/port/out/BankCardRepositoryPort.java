package com.example.projet_babin_anatole.domain.port.out;

import com.example.projet_babin_anatole.domain.model.BankCard;

import java.util.List;
import java.util.Optional;

/**
 * Output port for BankCard persistence operations.
 */
public interface BankCardRepositoryPort {

    BankCard save(BankCard bankCard);

    Optional<BankCard> findById(Long id);

    List<BankCard> findAll();

    List<BankCard> findByClientId(Long clientId);

    void deleteById(Long id);
}
