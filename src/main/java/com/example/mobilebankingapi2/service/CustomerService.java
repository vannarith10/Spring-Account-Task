package com.example.mobilebankingapi2.service;

import com.example.mobilebankingapi2.dto.CreateCustomerRequest;
import com.example.mobilebankingapi2.dto.CustomerResponse;
import com.example.mobilebankingapi2.dto.UpdateCustomerRequest;

import java.util.List;


public interface CustomerService {

    CustomerResponse createNewCustomer(CreateCustomerRequest createCustomerRequest);

    List<CustomerResponse> findAll();

    CustomerResponse findByPhoneNumber(String phoneNumber);

    CustomerResponse findByEmail (String email);

    CustomerResponse findById(Integer id);

    CustomerResponse updateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest);

    void deleteByPhoneNumber(String phoneNumber);

    void disableByPhoneNumber(String phoneNumber);
}
//want to return, we need DTO