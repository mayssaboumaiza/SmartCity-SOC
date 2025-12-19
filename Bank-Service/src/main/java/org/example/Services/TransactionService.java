package org.example.Services;


import org.example.entities.Transaction;
import org.example.Repositories.TransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import jakarta.jws.WebService;

@WebService
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction saveTransaction(Transaction tx) {
        if (transactionRepository.existsByTypeAndAmountAndAccountId(
                tx.getType(), tx.getAmount(), tx.getAccount().getId())) {
            return transactionRepository.findByTypeAndAmountAndAccountId(
                    tx.getType(), tx.getAmount(), tx.getAccount().getId());
        }
        return transactionRepository.save(tx);    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}

