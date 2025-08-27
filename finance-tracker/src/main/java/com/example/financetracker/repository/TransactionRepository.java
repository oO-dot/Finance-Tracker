package com.example.financetracker.repository;

import com.example.financetracker.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

// взаимодействие с БД. Spring Data JPA автоматически реализует базовые методы (save, findAll, findById, delete и т.д.).
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
