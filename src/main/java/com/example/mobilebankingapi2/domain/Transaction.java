package com.example.mobilebankingapi2.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@Entity // to create table
@Table(name = "transaction") // to set table name
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(length = 50)
    private String remark;

    @Column(nullable = false)
    private Boolean isDeleted;


    @ManyToOne(optional = false)
    private TransactionType transactionType;

    // Issues
    // Join with Account not AccountType
    @ManyToOne(optional = false)
    private Accounts senderAccount;


    @ManyToOne(optional = false)
    private Accounts receiverAccount;



}
