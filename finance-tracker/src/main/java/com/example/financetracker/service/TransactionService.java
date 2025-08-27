package com.example.financetracker.service;

import com.example.financetracker.dto.TransactionRequest;
import com.example.financetracker.dto.TransactionResponse;
import com.example.financetracker.model.Transaction;
import com.example.financetracker.repository.TransactionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.math.BigDecimal;
import java.util.Optional;
import java.util.stream.Collectors;


// TransactionService использует CurrencyService для конвертации валют и TransactionRepository для работы с базой данных.
@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TransactionService {

    final TransactionRepository transactionRepository;
    final CurrencyService currencyService;

    @Transactional
    public TransactionResponse createTransaction(TransactionRequest request) {

        Transaction transaction = new Transaction(
                request.getDescription(),
                request.getAmount(),
                request.getCurrencyCode()
        );

        if (!"RUB".equals(transaction.getCurrencyCode())) {

            BigDecimal amountInRub = currencyService.convertToRub(
                    request.getCurrencyCode(),
                    request.getAmount()
            ).block();
            transaction.setAmountInRub(amountInRub);
        } else {
            transaction.setAmountInRub(request.getAmount());
        }

        Transaction savedTransaction = transactionRepository.save(transaction);
        return convertToResponse(savedTransaction);

    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> getAllTransactions() {

        return transactionRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

    }

    @Transactional(readOnly = true)
    public Optional<TransactionResponse> getTransactionById(Long id) {

        return transactionRepository.findById(id)
                .map(this::convertToResponse);

    }

    @Transactional
    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public TransactionResponse convertToResponse(Transaction  transaction) {
        TransactionResponse response = new TransactionResponse();
        response.setId(transaction.getId());
        response.setDescription(transaction.getDescription());
        response.setAmount(transaction.getAmount());
        response.setCurrencyCode(transaction.getCurrencyCode());
        response.setAmountInRub(transaction.getAmountInRub());
        response.setDate(transaction.getDate());
        return response;
    }

}
