package com.example.mobilebankingapi2.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity // to create table
@Table(name = "account_type") // to set table name
public class AccountType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;



    @Column(nullable = false, unique = true, length = 50)
    private String typeName;



    @Column(nullable = false)
    private Boolean isActive;



    @OneToOne
    @JoinColumn(name = "account_id")
    private Accounts accounts;

}
