package com.example.projet_babin_anatole.infrastructure.adapter.in.rest.dto;

/**
 * DTO for transfer (virement) request.
 */
public class TransferRequest {
    
    private Long sourceId;
    private Long destId;
    private Double amount;

    public TransferRequest() {
    }

    public TransferRequest(Long sourceId, Long destId, Double amount) {
        this.sourceId = sourceId;
        this.destId = destId;
        this.amount = amount;
    }

    public Long getSourceId() {
        return sourceId;
    }

    public void setSourceId(Long sourceId) {
        this.sourceId = sourceId;
    }

    public Long getDestId() {
        return destId;
    }

    public void setDestId(Long destId) {
        this.destId = destId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
