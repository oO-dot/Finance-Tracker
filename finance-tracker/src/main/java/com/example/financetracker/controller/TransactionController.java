package com.example.financetracker.controller;

import com.example.financetracker.dto.TransactionRequest;
import com.example.financetracker.dto.TransactionResponse;
import com.example.financetracker.service.TransactionService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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
            @AuthenticationPrincipal UserDetails userDetails
    ) {

        try {
            String email = userDetails.getUsername();
            TransactionResponse response = transactionService.createTransaction(request, email);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }

    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        try {
            String email = userDetails.getUsername();
            List<TransactionResponse> transactions = transactionService.getAllTransactions(email);
            return ResponseEntity.ok(transactions);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactions(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails
    ) {

        String email = userDetails.getUsername();
        return transactionService.getTransactionById(id, email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails
            ) {

        String email = userDetails.getUsername();
        if (transactionService.getTransactionById(id, email).isPresent()) {
            transactionService.deleteTransaction(id, email);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

}
