package com.example.mobilebankingapi2.repository;

import com.example.mobilebankingapi2.domain.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountTypeRepository extends JpaRepository<AccountType, Integer> {

    Optional<AccountType> findByType(String type);
}
