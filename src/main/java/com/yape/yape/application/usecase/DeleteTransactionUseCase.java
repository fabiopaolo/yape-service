package com.yape.yape.application.usecase;

import com.yape.yape.domain.exception.TransactionNotFoundException;
import com.yape.yape.domain.port.TransactionRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteTransactionUseCase {

    private final TransactionRepositoryPort transactionRepositoryPort;

    public DeleteTransactionUseCase(TransactionRepositoryPort transactionRepositoryPort) {
        this.transactionRepositoryPort = transactionRepositoryPort;
    }

    public void execute(UUID externalId) {
        boolean exists = transactionRepositoryPort.existsByExternalId(externalId);
        if (!exists) {
            throw new TransactionNotFoundException("Transaction not found: " + externalId);
        }
        transactionRepositoryPort.deleteByExternalId(externalId);
    }
}
