package com.yape.yape.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Transaction {

    private final UUID transactionExternalId;
    private final UUID accountExternalIdDebit;
    private final UUID accountExternalIdCredit;
    private final TransactionType transactionType;
    private TransactionStatus status;
    private final BigDecimal value;
    private final Instant createdAt;

    public Transaction(
            UUID transactionExternalId,
            UUID accountExternalIdDebit,
            UUID accountExternalIdCredit,
            TransactionType transactionType,
            TransactionStatus status,
            BigDecimal value,
            Instant createdAt
    ) {
        this.transactionExternalId = transactionExternalId;
        this.accountExternalIdDebit = accountExternalIdDebit;
        this.accountExternalIdCredit = accountExternalIdCredit;
        this.transactionType = transactionType;
        this.status = status;
        this.value = value;
        this.createdAt = createdAt;
    }

    public UUID getTransactionExternalId() { return transactionExternalId; }
    public UUID getAccountExternalIdDebit() { return accountExternalIdDebit; }
    public UUID getAccountExternalIdCredit() { return accountExternalIdCredit; }
    public TransactionType getTransactionType() { return transactionType; }
    public TransactionStatus getStatus() { return status; }
    public BigDecimal getValue() { return value; }
    public Instant getCreatedAt() { return createdAt; }

    public void updateStatus(TransactionStatus newStatus) {
        this.status = newStatus;
    }
}
