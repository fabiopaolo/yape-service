package com.yape.yape.application.usecase;

import com.yape.yape.application.dto.CreateTransactionRequestDto;
import com.yape.yape.application.dto.TransactionCreatedEvent;
import com.yape.yape.application.dto.TransactionResponseDto;
import com.yape.yape.domain.model.Transaction;
import com.yape.yape.domain.model.TransactionStatus;
import com.yape.yape.domain.model.TransactionType;
import com.yape.yape.domain.port.EventPublisherPort;
import com.yape.yape.domain.port.TransactionRepositoryPort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class CreateTransactionUseCase {

    private final TransactionRepositoryPort transactionRepositoryPort;
    private final EventPublisherPort eventPublisherPort;

    public CreateTransactionUseCase(TransactionRepositoryPort transactionRepositoryPort,
                                    EventPublisherPort eventPublisherPort) {
        this.transactionRepositoryPort = transactionRepositoryPort;
        this.eventPublisherPort = eventPublisherPort;
    }

    public TransactionResponseDto execute(CreateTransactionRequestDto request) {
        UUID externalId = UUID.randomUUID();
        Instant now = Instant.now();

        Transaction transaction = new Transaction(
                externalId,
                request.getAccountExternalIdDebit(),
                request.getAccountExternalIdCredit(),
                TransactionType.TRANSFER,
                TransactionStatus.PENDING,
                request.getValue(),
                now
        );

        transactionRepositoryPort.save(transaction);

        TransactionCreatedEvent event = TransactionCreatedEvent.builder()
                .transactionExternalId(externalId)
                .accountExternalIdDebit(request.getAccountExternalIdDebit())
                .accountExternalIdCredit(request.getAccountExternalIdCredit())
                .tranferTypeId(request.getTranferTypeId())
                .value(request.getValue())
                .createdAt(now)
                .build();

        eventPublisherPort.publishTransactionCreated(event);

        return TransactionResponseDto.builder()
                .transactionExternalId(transaction.getTransactionExternalId())
                .transactionType(TransactionResponseDto.TransactionTypeDto.builder()
                        .name(transaction.getTransactionType().name())
                        .build())
                .transactionStatus(TransactionResponseDto.TransactionStatusDto.builder()
                        .name(transaction.getStatus().name())
                        .build())
                .value(transaction.getValue())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
