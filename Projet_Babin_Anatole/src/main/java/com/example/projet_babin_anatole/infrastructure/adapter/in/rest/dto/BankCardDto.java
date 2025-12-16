package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto;

/**
 * DTO for BankCard requests and responses.
 */
public class BankCardDto {
    
    private Long id;
    private String cardNumber;
    private String cardType;
    private Long clientId;

    public BankCardDto() {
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

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}
