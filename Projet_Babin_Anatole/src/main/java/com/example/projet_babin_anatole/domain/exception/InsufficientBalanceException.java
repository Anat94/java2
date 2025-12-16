package com.example.projet_babin_anatole.domain.exception;

/**
 * Exception thrown when there is insufficient balance for an operation.
 */
public class InsufficientBalanceException extends BusinessRuleException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
