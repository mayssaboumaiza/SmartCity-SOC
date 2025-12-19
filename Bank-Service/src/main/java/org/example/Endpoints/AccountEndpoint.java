package org.example.Endpoints;

import org.example.Services.AccountService;
import org.example.Services.CustomerService;
import org.example.entities.Account;
import org.example.entities.Customer;
import org.example.DTOs.AddAccountRequest;
import org.example.DTOs.AddAccountResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class AccountEndpoint {

    private static final String NAMESPACE_URI = "http://example.org/bankservice";

    private final AccountService accountService;
    private final CustomerService customerService;

    public AccountEndpoint(AccountService accountService, CustomerService customerService) {
        this.accountService = accountService;
        this.customerService = customerService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addAccountRequest")
    @ResponsePayload
    public AddAccountResponse addAccount(@RequestPayload AddAccountRequest request) {
        Customer customer = customerService.getCustomer(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Account account = new Account();
        account.setType(request.getType());
        account.setBalance(request.getBalance());
        account.setCustomer(customer);

        Account saved = accountService.saveAccount(account);

        AddAccountResponse response = new AddAccountResponse();
        response.setId(saved.getId());
        response.setType(saved.getType());
        response.setBalance(saved.getBalance());
        response.setCustomerId(saved.getCustomer() != null ? saved.getCustomer().getId() : null);
        return response;
    }
}
