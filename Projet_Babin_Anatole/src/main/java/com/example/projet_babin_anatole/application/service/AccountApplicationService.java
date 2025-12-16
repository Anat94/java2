package com.example.projet_babin_anatole.application.service;

import com.example.projet_babin_anatole.domain.exception.BusinessRuleException;
import com.example.projet_babin_anatole.domain.exception.EntityNotFoundException;
import com.example.projet_babin_anatole.domain.exception.InsufficientBalanceException;
import com.example.projet_babin_anatole.domain.model.Account;
import com.example.projet_babin_anatole.domain.model.AccountCourant;
import com.example.projet_babin_anatole.domain.model.AccountEpargne;
import com.example.projet_babin_anatole.domain.port.in.AccountUseCase;
import com.example.projet_babin_anatole.domain.port.out.AccountRepositoryPort;
import com.example.projet_babin_anatole.domain.port.out.ClientRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application service implementing Account use cases.
 */
@Service
public class AccountApplicationService implements AccountUseCase {

    private static final double DANGEROUS_BALANCE_THRESHOLD = -5000.0;

    private final AccountRepositoryPort accountRepository;
    private final ClientRepositoryPort clientRepository;

    public AccountApplicationService(AccountRepositoryPort accountRepository, 
                                    ClientRepositoryPort clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public AccountCourant createCourantAccount(Long clientId, Double initialBalance) {
        // Verify client exists
        clientRepository.findById(clientId)
                .orElseThrow(() -> new EntityNotFoundException("Client", clientId));

        AccountCourant account = new AccountCourant();
        account.setClientId(clientId);
        account.setBalance(initialBalance);
        account.setAccountNumber("C-" + System.currentTimeMillis());

        return (AccountCourant) accountRepository.save(account);
    }

    @Override
    public AccountEpargne createEpargneAccount(Long clientId, Double initialBalance) {
        // Verify client exists
        clientRepository.findById(clientId)
                .orElseThrow(() -> new EntityNotFoundException("Client", clientId));

        AccountEpargne account = new AccountEpargne();
        account.setClientId(clientId);
        account.setBalance(initialBalance);
        account.setAccountNumber("E-" + System.currentTimeMillis());

        return (AccountEpargne) accountRepository.save(account);
    }

    @Override
    @Transactional
    public void performTransfer(Long sourceAccountId, Long destinationAccountId, Double amount) {
        if (amount <= 0) {
            throw new BusinessRuleException("Transfer amount must be positive");
        }

        Account sourceAccount = accountRepository.findById(sourceAccountId)
                .orElseThrow(() -> new EntityNotFoundException("Source Account", sourceAccountId));

        Account destinationAccount = accountRepository.findById(destinationAccountId)
                .orElseThrow(() -> new EntityNotFoundException("Destination Account", destinationAccountId));

        if (!sourceAccount.canDebit(amount)) {
            throw new InsufficientBalanceException("Insufficient balance for transfer");
        }

        sourceAccount.debit(amount);
        destinationAccount.credit(amount);

        accountRepository.save(sourceAccount);
        accountRepository.save(destinationAccount);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public List<Account> auditDangerousAccounts() {
        return accountRepository.findAll().stream()
                .filter(account -> account.getBalance() < DANGEROUS_BALANCE_THRESHOLD)
                .collect(Collectors.toList());
    }
}
