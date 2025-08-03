package com.example.mobilebankingapi2.repository;

import com.example.mobilebankingapi2.domain.KYC;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;


public interface KYCRepository extends CrudRepository<KYC,Integer> {

    @Query(value = """
        Select Exists (Select k from KYC k Where k.id = ?1)
        """)
    boolean existsByKycId(Integer id);

    @Modifying
    @Query(value = """
        Update KYC k
        Set k.isVerified = true
        Where k.id = ?1
        """)
    void verifyById(Integer id);


    boolean existsByNationalCardId(String nationalCardId);
}
