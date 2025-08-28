package com.example.financetracker.controller;

import com.example.financetracker.dto.TransactionRequest;
import com.example.financetracker.dto.TransactionResponse;
import com.example.financetracker.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TransactionController {

    final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> saveTransaction(
            @Valid @RequestBody TransactionRequest request,
            @RequestParam Long userId
    ) {

        try {
            TransactionResponse response = transactionService.createTransaction(request, userId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }

    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions(
            @RequestParam Long userId
    ) {
        try {
            List<TransactionResponse> transactions = transactionService.getAllTransactions(userId);
            return ResponseEntity.ok(transactions);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactions(
            @PathVariable Long id,
            @RequestParam Long userId
    ) {

        return transactionService.getTransactionById(id, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable Long id,
            @RequestParam Long userId
            ) {
        if (transactionService.getTransactionById(id, userId).isPresent()) {
            transactionService.deleteTransaction(id, userId);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

}
