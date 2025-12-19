package org.example.Repositories;

import org.example.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    boolean existsByTypeAndAmountAndAccountId(String type, double amount, Long accountId);
    Transaction findByTypeAndAmountAndAccountId(String type, double amount, Long accountId);

}

