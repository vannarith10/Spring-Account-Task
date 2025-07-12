package com.example.mobilebankingapi2.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity // to create table
@Table(name = "customers") // to set table name
public class Customer {

    //After use @Entity, It needs primary key
    //So id will become primary key

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;



    @Column(nullable = false)
    private String fullName;



    @Column(length = 15, nullable = false)
    private String gender;



    @Column(unique = true)
    private String email;



    @Column(unique = true)
    private String phoneNumber;



    @Column(columnDefinition = "Text")
    private String remark;



    @Column(nullable = false)
    private Boolean status;


    /// //////////////////////////////
    @OneToMany(mappedBy = "customer")
    private List<Accounts> accounts;



    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private KYC kyc;
}
