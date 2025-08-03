package com.example.mobilebankingapi2.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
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

    @Column(nullable = false)
    private LocalDate dob;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String phoneNumber;

    @Column(columnDefinition = "Text")
    private String remark;



    @Column(length = 100)
    private String address;

    @Column(length = 100)
    private String cityOrProvince;

    @Column(length = 100)
    private String country;

    @Column(length = 100)
    private String zipCode;



    @Column(length = 100)
    private String employmentType;

    @Column(length = 100)
    private String position;

    @Column(length = 100)
    private String companyName;

    @Column(length = 100)
    private String mainSourceOfIncome;

    @Column(length = 100)
    private BigDecimal monthlyIncomeRange;




    @Column(nullable = false)
    private Boolean isDeleted;


    /// //////////////////////////////
    @OneToMany(mappedBy = "customer")
    private List<Accounts> accounts;



    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private KYC kyc;


    @ManyToOne
    private CustomerSegment customerSegment;
}









