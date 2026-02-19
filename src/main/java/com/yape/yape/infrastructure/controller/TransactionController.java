package com.yape.yape.infrastructure.controller;

import com.yape.yape.application.dto.CreateTransactionRequestDto;
import com.yape.yape.application.dto.DeleteTransactionResponseDto;
import com.yape.yape.application.dto.TransactionResponseDto;
import com.yape.yape.application.dto.UpdateTransactionRequestDto;
import com.yape.yape.application.usecase.CreateTransactionUseCase;
import com.yape.yape.application.usecase.DeleteTransactionUseCase;
import com.yape.yape.application.usecase.GetTransactionUseCase;
import com.yape.yape.application.usecase.UpdateTransactionUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final CreateTransactionUseCase createTransactionUseCase;
    private final GetTransactionUseCase getTransactionUseCase;
    private final DeleteTransactionUseCase deleteTransactionUseCase;
    private  final UpdateTransactionUseCase updateTransactionUseCase;

    public TransactionController(CreateTransactionUseCase createTransactionUseCase, GetTransactionUseCase getTransactionUseCase, DeleteTransactionUseCase deleteTransactionUseCase, UpdateTransactionUseCase updateTransactionUseCase) {
        this.createTransactionUseCase = createTransactionUseCase;
        this.getTransactionUseCase = getTransactionUseCase;
        this.deleteTransactionUseCase = deleteTransactionUseCase;
        this.updateTransactionUseCase = updateTransactionUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponseDto create(@Valid @RequestBody CreateTransactionRequestDto request) {
        return createTransactionUseCase.execute(request);
    }
    @GetMapping("/{externalId}")
    public TransactionResponseDto get(@PathVariable("externalId") java.util.UUID externalId) {
        return getTransactionUseCase.execute(externalId);
    }
    @DeleteMapping("/{externalId}")
    public ResponseEntity<DeleteTransactionResponseDto> delete(@PathVariable UUID externalId) {
        deleteTransactionUseCase.execute(externalId);

        DeleteTransactionResponseDto body = DeleteTransactionResponseDto.builder()
                .code("TRANSACTION_DELETED")
                .message("Transaction deleted successfully")
                .transactionExternalId(externalId)
                .deletedAt(Instant.now())
                .build();

        return ResponseEntity.ok(body);
    }

    @PutMapping("/{externalId}")
    public TransactionResponseDto update(
            @PathVariable UUID externalId,
            @Valid @RequestBody UpdateTransactionRequestDto request
    ) {
        return updateTransactionUseCase.execute(externalId, request);
    }

}
