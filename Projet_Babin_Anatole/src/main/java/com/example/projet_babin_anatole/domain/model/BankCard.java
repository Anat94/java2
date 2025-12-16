package com.example.projet_babin_anatole.domain.model;

/**
 * Domain model representing a bank card.
 */
public class BankCard {

    private Long id;
    private String cardNumber;
    private CardType cardType;
    private Long clientId;

    public BankCard() {
    }

    public BankCard(Long id, String cardNumber, CardType cardType, Long clientId) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.cardType = cardType;
        this.clientId = clientId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public CardType getCardType() {
        return cardType;
    }

    public void setCardType(CardType cardType) {
        this.cardType = cardType;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}
