package com.example.mobilebankingapi2.controller;

import com.example.mobilebankingapi2.dto.AccountResponse;
import com.example.mobilebankingapi2.dto.CreateAccountRequest;
import com.example.mobilebankingapi2.dto.CustomerResponse;
import com.example.mobilebankingapi2.dto.UpdateAccountRequest;
import com.example.mobilebankingapi2.repository.AccountRepository;
import com.example.mobilebankingapi2.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public AccountResponse createNew(@Valid @RequestBody CreateAccountRequest createAccountRequest) {
        return accountService.createAccount(createAccountRequest);
    }



    @GetMapping
    public List<AccountResponse> findAll(){
        return accountService.findAll();
    }


    @GetMapping("/account/{accountNumber}")
    public AccountResponse findByAccountNumber(@PathVariable String accountNumber) {
        return accountService.findByAccountNumber(accountNumber);
    }



    @GetMapping("/customer/{customerId}")
    public AccountResponse findByCustomerId(@PathVariable Integer customerId) {
        return accountService.findByCustomerId(customerId);
    }


    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/delete/{accountNumber}")
    public void deleteByAccountNumber(@PathVariable String accountNumber) {
        accountService.deleteByAccountNumber(accountNumber);
    }


    @PatchMapping("/update/{accountNumber}")
    public AccountResponse updateAccount(@PathVariable String accountNumber, @RequestBody UpdateAccountRequest updateAccountRequest) {
        return accountService.updateByAccountNumber(accountNumber, updateAccountRequest);
    }



    @PatchMapping("/disable/{accountNumber}")
    public void disableAccount(@PathVariable String accountNumber) {
        accountService.disableAccount(accountNumber);
    }

}
