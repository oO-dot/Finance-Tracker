package com.example.financetracker.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDate;

// DTO для исходящих данных к пользователю (ответ с данными транзакции)
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TransactionResponse {

    Long id;
    String description;
    BigDecimal amount;
    String currencyCode;
    BigDecimal amountInRub;
    LocalDate date;

}
