package com.example.mobilebankingapi2.service;

import com.example.mobilebankingapi2.domain.Accounts;
import com.example.mobilebankingapi2.dto.AccountResponse;
import com.example.mobilebankingapi2.dto.CreateAccountRequest;
import com.example.mobilebankingapi2.dto.UpdateAccountRequest;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(CreateAccountRequest createAccountRequest);

    List<AccountResponse> findAll();

    AccountResponse findByAccountNumber(String accountNumber);

    AccountResponse findByCustomerId(Integer customerId);

    void deleteByAccountNumber(String accountNumber);

    AccountResponse updateByAccountNumber(String accountNumber, UpdateAccountRequest updateAccountRequest);

    void disableAccount(String accountNumber);
}
