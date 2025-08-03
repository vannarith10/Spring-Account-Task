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
    private Integer id;

    @Column(unique = true, nullable = false, length = 50)
    private String nationalCardId;

    @Column(nullable = false)
    private Boolean isVerified;

    @Column(nullable = false)
    private Boolean isDeleted;



    //KYC primary key is the value from Customer

//    @OneToOne(optional = false)
//    @MapsId //Used to map this relationship into id on the top (value of id = customer_id)
//    @JoinColumn(name = "customer_id")
//    private Customer customer;


    @OneToOne(optional = false)
    @MapsId
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
