package com.yape.yape.application.usecase;

import com.yape.yape.domain.model.Transaction;
import com.yape.yape.domain.model.TransactionStatus;
import com.yape.yape.domain.port.TransactionRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UpdateTransactionStatusUseCase {

    private final TransactionRepositoryPort transactionRepositoryPort;

    public UpdateTransactionStatusUseCase(TransactionRepositoryPort transactionRepositoryPort) {
        this.transactionRepositoryPort = transactionRepositoryPort;
    }

    public void execute(UUID transactionExternalId, TransactionStatus status) {
        Transaction tx = transactionRepositoryPort.findByExternalId(transactionExternalId)
                .orElseThrow(() -> new IllegalStateException("Transaction not found: " + transactionExternalId));

        tx.updateStatus(status);
        transactionRepositoryPort.save(tx);
    }
}
