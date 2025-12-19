package org.example.Services;

import jakarta.jws.WebService;

import org.example.entities.Account;
import org.example.Repositories.AccountRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@WebService
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account saveAccount(Account account) {
        if (accountRepository.existsByTypeAndCustomerId(
                account.getType(),
                account.getCustomer().getId())) {
            return accountRepository.findByTypeAndCustomerId(
                    account.getType(),
                    account.getCustomer().getId());
        }
        return accountRepository.save(account);    }

    public Optional<Account> getAccount(Long id) {
        return accountRepository.findById(id);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}

