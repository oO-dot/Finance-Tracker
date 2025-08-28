package com.example.financetracker.service;

import com.example.financetracker.dto.TransactionRequest;
import com.example.financetracker.dto.TransactionResponse;
import com.example.financetracker.model.Transaction;
import com.example.financetracker.repository.TransactionRepository;
import com.example.financetracker.model.User;
import com.example.financetracker.repository.UserRepository;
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
    final UserService userService;

    @Transactional
    public TransactionResponse createTransaction(TransactionRequest request, Long userId) {

        User user = userService.getUserById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Transaction transaction = new Transaction(
                request.getDescription(),
                request.getAmount(),
                request.getCurrencyCode(),
                user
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
    public List<TransactionResponse> getAllTransactions(Long userId) {

        User user = userService.getUserById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        return transactionRepository.findByUser(user).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

    }

    @Transactional(readOnly = true)
    public Optional<TransactionResponse> getTransactionById(Long id, Long userId) {

        User user = userService.getUserById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        return transactionRepository.findById(id)
                .filter(transaction -> transaction.getUser().getId().equals(userId))
                .map(this::convertToResponse);

    }

    @Transactional
    public void deleteTransaction(Long id, Long userId) {

        User user = userService.getUserById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        transactionRepository.findById(id)
                .filter(transaction -> transaction.getUser().getId().equals(userId))
                .ifPresent(transactionRepository::delete);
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
