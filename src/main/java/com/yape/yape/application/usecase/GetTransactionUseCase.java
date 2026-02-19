package com.yape.yape.application.usecase;

import com.yape.yape.application.dto.TransactionResponseDto;
import com.yape.yape.domain.model.Transaction;
import com.yape.yape.domain.port.TransactionRepositoryPort;
import com.yape.yape.domain.exception.TransactionNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetTransactionUseCase {

    private final TransactionRepositoryPort transactionRepositoryPort;

    public GetTransactionUseCase(TransactionRepositoryPort transactionRepositoryPort) {
        this.transactionRepositoryPort = transactionRepositoryPort;
    }

    public TransactionResponseDto execute(UUID externalId) {
        Transaction tx = transactionRepositoryPort.findByExternalId(externalId)
                .orElseThrow(() ->
                        new TransactionNotFoundException("Transaction not found: " + externalId)
                );

        return TransactionResponseDto.builder()
                .transactionExternalId(tx.getTransactionExternalId())
                .transactionType(TransactionResponseDto.TransactionTypeDto.builder()
                        .name(tx.getTransactionType().name())
                        .build())
                .transactionStatus(TransactionResponseDto.TransactionStatusDto.builder()
                        .name(tx.getStatus().name())
                        .build())
                .value(tx.getValue())
                .createdAt(tx.getCreatedAt())
                .build();
    }
}
