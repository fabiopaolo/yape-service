package com.yape.yape.application.usecase;

import com.yape.yape.application.dto.UpdateTransactionRequestDto;
import com.yape.yape.application.dto.TransactionResponseDto;
import com.yape.yape.domain.exception.TransactionAlreadyFinalizedException;
import com.yape.yape.domain.exception.TransactionNotFoundException;
import com.yape.yape.domain.model.Transaction;
import com.yape.yape.domain.model.TransactionStatus;
import com.yape.yape.domain.port.TransactionRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UpdateTransactionUseCase {

    private final TransactionRepositoryPort transactionRepositoryPort;

    public UpdateTransactionUseCase(TransactionRepositoryPort transactionRepositoryPort) {
        this.transactionRepositoryPort = transactionRepositoryPort;
    }

    public TransactionResponseDto execute(UUID externalId, UpdateTransactionRequestDto request) {
        Transaction current = transactionRepositoryPort.findByExternalId(externalId)
                .orElseThrow(() -> new TransactionNotFoundException("Transaction not found: " + externalId));

        if (current.getStatus() != TransactionStatus.APPROVED) {
            throw new TransactionAlreadyFinalizedException(
                    "Transaction cannot be updated unless status is PENDING. Current status: " + current.getStatus()
            );
        }

        Transaction updated = new Transaction(
                current.getTransactionExternalId(),
                request.getAccountExternalIdDebit(),
                request.getAccountExternalIdCredit(),
                current.getTransactionType(),
                current.getStatus(),
                request.getValue(),
                current.getCreatedAt()
        );

        transactionRepositoryPort.save(updated);

        return TransactionResponseDto.builder()
                .transactionExternalId(updated.getTransactionExternalId())
                .transactionType(TransactionResponseDto.TransactionTypeDto.builder()
                        .name(updated.getTransactionType().name())
                        .build())
                .transactionStatus(TransactionResponseDto.TransactionStatusDto.builder()
                        .name(updated.getStatus().name())
                        .build())
                .value(updated.getValue())
                .createdAt(updated.getCreatedAt())
                .build();
    }
}
