package com.example.mobilebankingapi2.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//Know Your Customer
@Getter
@Setter
@NoArgsConstructor
@Entity // to create table
@Table(name = "kyc") // to set table name
public class KYC {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; //UUID


    private String nationalIdCard;


    private Boolean isVerified;


    private Boolean isDeleted;



    //KYC primary key is the value from Customer
    @OneToOne
    @MapsId //Used to map this relationship into id on the top (value of id = customer_id)
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
