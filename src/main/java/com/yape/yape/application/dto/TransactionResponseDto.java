package com.yape.yape.application.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
public class TransactionResponseDto {

    private UUID transactionExternalId;

    private TransactionTypeDto transactionType;
    private TransactionStatusDto transactionStatus;

    private BigDecimal value;
    private Instant createdAt;

    @Getter
    @Builder
    public static class TransactionTypeDto {
        private String name;
    }

    @Getter
    @Builder
    public static class TransactionStatusDto {
        private String name;
    }
}
