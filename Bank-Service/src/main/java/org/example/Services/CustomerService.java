package org.example.Services;

import jakarta.jws.WebService;
import org.example.entities.Customer;
import org.example.Repositories.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@WebService
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer saveCustomer(Customer customer) {
        if (customerRepository.existsByEmail(customer.getEmail())) {
            return customerRepository.findByEmail(customer.getEmail());
        }
        return customerRepository.save(customer);    }

    public Optional<Customer> getCustomer(Long id) {
        return customerRepository.findById(id);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
