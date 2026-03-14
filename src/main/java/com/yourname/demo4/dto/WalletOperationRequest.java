package com.yourname.demo4.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public class WalletOperationRequest {

    @NotNull(message = "Wallet ID must not be null")
    @JsonProperty("valletId")
    private UUID walletId;

    @NotNull(message = "Operation type must not be null")
    private OperationType operationType;

    @NotNull(message = "Amount must not be null")
    @Positive(message = "Amount must be greater than zero")
    private Long amount;

    public WalletOperationRequest() {
    }

    public UUID getWalletId() {
        return walletId;
    }

    public void setWalletId(UUID walletId) {
        this.walletId = walletId;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }
}
