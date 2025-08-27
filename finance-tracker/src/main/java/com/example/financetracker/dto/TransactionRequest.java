package com.example.financetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

// DTO для входящих данных от пользователя (запрос на создание транзакции)
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TransactionRequest {

    @NotBlank(message = "Description is mandatory")
    String description;

    @NotNull(message = "Amount is mandatory") // не может быть пустым
    @Positive(message = "Amount must be positive") // число должно быть больше 0
    BigDecimal amount;

    @NotBlank(message = "Currency code is mandatory")
    String currencyCode;

}
