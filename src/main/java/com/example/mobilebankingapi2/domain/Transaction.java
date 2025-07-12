package com.example.mobilebankingapi2.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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



    @Column(nullable = false, length = 100)
    private Integer transactionNumber;



    @Column(nullable = false)
    private Double amount;
    private LocalDate transactionDate;



    @Column(nullable = false)
    private Boolean isProcessed;


    // Issues
    // Join with Account not AccountType
    @OneToOne
    @JoinColumn(name = "sender_account")
    private Accounts senderAccount;



    @OneToOne
    @JoinColumn(name = "receiver_account")
    private Accounts receiverAccount;



    @OneToOne
    @JoinColumn(name = "transaction_type")
    private TransactionType transactionType;

}
