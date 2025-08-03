package com.example.mobilebankingapi2.repository;

import com.example.mobilebankingapi2.domain.Accounts;
import com.example.mobilebankingapi2.dto.AccountResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Accounts, Integer> {

    boolean existsByAccountNumber(String accountNumber);

    Optional<Accounts> findByAccountNumber(String accountNumber);

    Optional<Accounts> findByCustomerId(Integer customerId);

    boolean existsByCustomerId(Integer customerId);




}
