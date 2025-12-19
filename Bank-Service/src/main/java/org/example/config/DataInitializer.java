package org.example.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.example.Services.CustomerService;
import org.example.Services.AccountService;
import org.example.Services.TransactionService;
import org.example.entities.Customer;
import org.example.entities.Account;
import org.example.entities.Transaction;

import java.time.LocalDateTime;

@Profile("dev")

public class DataInitializer implements CommandLineRunner {

    private final CustomerService customerService;
    private final AccountService accountService;
    private final TransactionService transactionService;

    public DataInitializer(CustomerService customerService,
                           AccountService accountService,
                           TransactionService transactionService) {
        this.customerService = customerService;
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    @Override
    public void run(String... args) throws Exception {

        Customer alice = Customer.builder()
                .name("Alice")
                .email("alice@example.com")
                .build();

        Customer bob = Customer.builder()
                .name("Bob")
                .email("bob@example.com")
                .build();

        alice = customerService.saveCustomer(alice);
        bob = customerService.saveCustomer(bob);

        Account account1 = Account.builder()
                .type("CHECKING")
                .balance(1000)
                .customer(alice)
                .build();

        Account account2 = Account.builder()
                .type("SAVINGS")
                .balance(5000)
                .customer(bob)
                .build();

        account1 = accountService.saveAccount(account1);
        account2 = accountService.saveAccount(account2);

        Transaction tx1 = Transaction.builder()
                .type("DEPOSIT")
                .amount(500)
                .timestamp(LocalDateTime.now())
                .account(account1)
                .build();

        Transaction tx2 = Transaction.builder()
                .type("WITHDRAW")
                .amount(200)
                .timestamp(LocalDateTime.now())
                .account(account2)
                .build();

        transactionService.saveTransaction(tx1);
        transactionService.saveTransaction(tx2);

        System.out.println("Base initialisée.");
    }

}
