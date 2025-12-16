package com.example.projet_babin_anatole.domain.port.in;

import com.example.projet_babin_anatole.domain.model.Account;
import com.example.projet_babin_anatole.domain.model.AccountCourant;
import com.example.projet_babin_anatole.domain.model.AccountEpargne;

import java.util.List;

/**
 * Input port (use case) for Account operations.
 * This interface defines the business operations available for accounts.
 */
public interface AccountUseCase {

    /**
     * Creates a new current account for a client.
     */
    AccountCourant createCourantAccount(Long clientId, Double initialBalance);

    /**
     * Creates a new savings account for a client.
     */
    AccountEpargne createEpargneAccount(Long clientId, Double initialBalance);

    /**
     * Performs a transfer between two accounts.
     */
    void performTransfer(Long sourceAccountId, Long destinationAccountId, Double amount);

    /**
     * Lists all accounts.
     */
    List<Account> getAllAccounts();

    /**
     * Audits accounts with balance below threshold.
     */
    List<Account> auditDangerousAccounts();
}
