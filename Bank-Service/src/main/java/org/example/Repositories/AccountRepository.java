package org.example.Repositories;

import org.example.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByTypeAndCustomerId(String type, Long customerId);
    Account findByTypeAndCustomerId(String type, Long customerId);

}

