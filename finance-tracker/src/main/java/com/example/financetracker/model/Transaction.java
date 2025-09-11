package com.example.financetracker.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String description; // Описание транзакции (например, "Покупка продуктов", "Оплата услуг").

    @Column(nullable = false, precision = 19, scale = 4)
    BigDecimal amount;

    @Column(name = "currency_code", nullable = false, length = 3)
    String currencyCode; // Код валюты операции (USD, EUR, RUB и т.д.). Хранится в верхнем регистре для консистентности.

    @Column(name = "amount_in_rub", precision = 19, scale = 4)
    BigDecimal amountInRub; // Результат конвертации. Нужен для приведения всех операций к единой валюте учета.

    @Column(nullable = false)
    LocalDate date; // Дата операции. Устанавливается автоматически в момент создания записи.

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @PrePersist
    public void prePersist() {
        this.date = LocalDate.now();
    }

    public Transaction(String description, BigDecimal amount, String currencyCode, User user) {
        this.description = description;
        this.amount = amount;
        this.currencyCode = currencyCode.toUpperCase();
        this.user = user;
    }


}
