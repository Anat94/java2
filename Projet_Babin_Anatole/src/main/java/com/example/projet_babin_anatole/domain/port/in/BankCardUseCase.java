package com.example.projet_babin_anatole.domain.port.in;

import com.example.projet_babin_anatole.domain.model.BankCard;
import com.example.projet_babin_anatole.domain.model.CardType;

import java.util.List;

/**
 * Input port (use case) for BankCard operations.
 */
public interface BankCardUseCase {

    /**
     * Issues a new bank card for a client.
     */
    BankCard issueCard(Long clientId, CardType cardType);

    /**
     * Lists all bank cards.
     */
    List<BankCard> getAllCards();
}
