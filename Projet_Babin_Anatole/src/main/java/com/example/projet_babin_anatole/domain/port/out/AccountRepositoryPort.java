package com.example.projet_babin_anatole.domain.port.out;

import com.example.projet_babin_anatole.domain.model.Account;

import java.util.List;
import java.util.Optional;

/**
 * Output port for Account persistence operations.
 * This interface defines what the domain needs from the persistence layer.
 */
public interface AccountRepositoryPort {

    Account save(Account account);

    Optional<Account> findById(Long id);

    List<Account> findAll();

    List<Account> findByClientId(Long clientId);

    void deleteById(Long id);
}
