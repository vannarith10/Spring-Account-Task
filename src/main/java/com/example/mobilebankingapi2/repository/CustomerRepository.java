package com.example.mobilebankingapi2.repository;

import com.example.mobilebankingapi2.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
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


    List<Customer> findAllByIsDeletedFalse();
    Optional<Customer> findByPhoneNumberAndIsDeletedFalse(String phoneNumber);
    Optional<Customer> findByEmailAndIsDeletedFalse(String email);



    // JPQL
    @Query(value = """
        SELECT EXISTS (SELECT c From Customer c
                Where c.phoneNumber = ?1)
        """)
    boolean isExistsByPhoneNumber(String phoneNumber);


    @Modifying
    @Query(value = """
            Update Customer c
            Set c.isDeleted = true
            Where c.phoneNumber = :phoneNumber
            """
    )
    void disableByPhoneNumber(String phoneNumber);




}
