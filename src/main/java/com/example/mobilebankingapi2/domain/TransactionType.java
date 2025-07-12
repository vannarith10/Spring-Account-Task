package com.example.mobilebankingapi2.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity // to create table
@Table(name = "table") // to set table name
public class TransactionType {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;



    @Column(nullable = false, unique = true, length = 50)
    private String typeName;



    @Column(nullable = false)
    private Boolean isActive;



    @OneToOne
    @JoinColumn(name = "transaction")
    private Transaction transaction;

}
