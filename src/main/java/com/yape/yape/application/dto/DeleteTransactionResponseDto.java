package com.yape.yape.application.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class DeleteTransactionResponseDto {
    private String code;
    private String message;
    private UUID transactionExternalId;
    private Instant deletedAt;
}
