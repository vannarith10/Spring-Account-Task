package com.example.mobilebankingapi2.repository;

import com.example.mobilebankingapi2.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {

    // Checking validation, JPA handles this task
    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);
    boolean existsById(Integer id);



    // Optional is a container that contains only one
    // In this case, Optional contains one Customer when find success
    Optional<Customer> findByPhoneNumber(String phoneNumber);
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findById(Integer id);
}
