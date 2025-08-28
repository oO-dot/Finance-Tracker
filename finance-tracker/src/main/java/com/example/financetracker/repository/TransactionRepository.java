package com.example.financetracker.repository;

import com.example.financetracker.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.financetracker.model.User;

import java.util.List;


// взаимодействие с БД. Spring Data JPA автоматически реализует базовые методы (save, findAll, findById, delete и т.д.).
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Добавляем метод для поиска транзакций по пользователю
    List<Transaction> findByUser(User user);
}
