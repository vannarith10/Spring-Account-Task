package com.example.mobilebankingapi2.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@Entity // to create table
@Table(name = "transaction_type") // to set table name
public class TransactionType {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;


    @Column(nullable = false, unique = true, length = 100)
    private String type;


    @Column(nullable = false)
    private Boolean isDeleted;


    @OneToMany(mappedBy = "transactionType")
    private List<Transaction> transaction;

}
