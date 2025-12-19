package org.example.Endpoints;

import org.example.Services.TransactionService;
import org.example.Services.AccountService;
import org.example.entities.Transaction;
import org.example.entities.Account;
import org.example.DTOs.AddTransactionRequest;
import org.example.DTOs.AddTransactionResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.time.LocalDateTime;

@Endpoint
public class TransactionEndpoint {

    private static final String NAMESPACE_URI = "http://example.org/bankservice";

    private final TransactionService transactionService;
    private final AccountService accountService;

    public TransactionEndpoint(TransactionService transactionService, AccountService accountService) {
        this.transactionService = transactionService;
        this.accountService = accountService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addTransactionRequest")
    @ResponsePayload
    public AddTransactionResponse addTransaction(@RequestPayload AddTransactionRequest request) {
        Account account = accountService.getAccount(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Transaction transaction = new Transaction();
        transaction.setType(request.getType());
        transaction.setAmount(request.getAmount());
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setAccount(account);

        Transaction saved = transactionService.saveTransaction(transaction);

        AddTransactionResponse response = new AddTransactionResponse();
        response.setId(saved.getId());
        response.setType(saved.getType());
        response.setAmount(saved.getAmount());
        response.setAccountId(saved.getAccount() != null ? saved.getAccount().getId() : null);
        return response;
    }
}
