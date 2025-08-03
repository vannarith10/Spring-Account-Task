package com.example.mobilebankingapi2.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity //to create table
@Table(name = "accounts") // to set table name
public class Accounts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(unique = true, length = 9, nullable = false, updatable = false)
    private String accountNumber;


    @Column(nullable = false, length = 50)
    private String accountName;



    @Column(nullable = false, length = 50)
    private String accountCurrency;


    @Column(nullable = false)
    private BigDecimal balance;


    @Column(nullable = false)
    private BigDecimal overLimit;


    @Column(nullable = false)
    private Boolean isHide;


    @Column(nullable = false)
    private Boolean isDeleted;


    @ManyToOne //many to one --> doesn't have mappedBy
    @JoinColumn(nullable = false, name = "customer_id", referencedColumnName = "id") // set column name = customer_id
    private Customer customer; // auto name = customer_id


    @ManyToOne
    private AccountType accountType;


}
