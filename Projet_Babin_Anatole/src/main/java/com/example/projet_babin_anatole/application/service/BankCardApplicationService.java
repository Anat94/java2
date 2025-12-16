package com.example.projet_babin_anatole.application.service;

import com.example.projet_babin_anatole.domain.exception.EntityNotFoundException;
import com.example.projet_babin_anatole.domain.model.BankCard;
import com.example.projet_babin_anatole.domain.model.CardType;
import com.example.projet_babin_anatole.domain.port.in.BankCardUseCase;
import com.example.projet_babin_anatole.domain.port.out.BankCardRepositoryPort;
import com.example.projet_babin_anatole.domain.port.out.ClientRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Application service implementing BankCard use cases.
 */
@Service
public class BankCardApplicationService implements BankCardUseCase {

    private final BankCardRepositoryPort bankCardRepository;
    private final ClientRepositoryPort clientRepository;

    public BankCardApplicationService(BankCardRepositoryPort bankCardRepository, 
                                     ClientRepositoryPort clientRepository) {
        this.bankCardRepository = bankCardRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public BankCard issueCard(Long clientId, CardType cardType) {
        // Verify client exists
        clientRepository.findById(clientId)
                .orElseThrow(() -> new EntityNotFoundException("Client", clientId));

        BankCard card = new BankCard();
        card.setClientId(clientId);
        card.setCardType(cardType);
        card.setCardNumber(UUID.randomUUID().toString().substring(0, 16));

        return bankCardRepository.save(card);
    }

    @Override
    public List<BankCard> getAllCards() {
        return bankCardRepository.findAll();
    }
}
