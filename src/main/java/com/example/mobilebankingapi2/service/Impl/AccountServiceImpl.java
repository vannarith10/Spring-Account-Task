package com.example.mobilebankingapi2.service.Impl;

import com.example.mobilebankingapi2.domain.Accounts;
import com.example.mobilebankingapi2.domain.Customer;
import com.example.mobilebankingapi2.dto.AccountResponse;
import com.example.mobilebankingapi2.dto.CreateAccountRequest;
import com.example.mobilebankingapi2.dto.UpdateAccountRequest;
import com.example.mobilebankingapi2.mapper.AccountMapper;
import com.example.mobilebankingapi2.repository.AccountRepository;
import com.example.mobilebankingapi2.repository.CustomerRepository;
import com.example.mobilebankingapi2.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;




    // Create Account
    @Override
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest) {

        Customer customer = customerRepository.findById(createAccountRequest.id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));


        if(accountRepository.existsById(createAccountRequest.id())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Customer already exists...!");
        }


        Accounts account = new Accounts();

        account.setAccountCurrency(createAccountRequest.accountCurrency());
        account.setCustomer(customer);
        account.setBalance(0.00);
        account.setIsDeleted(false);


        String random;
        do {
            random = String.format("%09d", new SecureRandom().nextInt(1_000_000_000));
        } while (accountRepository.existsByAccountNumber(random));
        account.setAccountNumber(random);


        Accounts save = accountRepository.save(account);

        return accountMapper.toAccountResponse(save);
    }




    // Get All Accounts
    @Override
    public List<AccountResponse> findAll() {
        List<Accounts> accounts = accountRepository.findAll();
        return accountRepository.findAll()
                .stream()
                .map(accountMapper::toAccountResponse)
                .toList();
    }





    // Find Account By AccountNumber
    @Override
    public AccountResponse findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .map(accountMapper::toAccountResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Account not found...!"));
    }




    // Find Account By CustomerId
    @Override
    public AccountResponse findByCustomerId(Integer customerId) {
        return accountRepository.findByCustomerId(customerId)
                .map(accountMapper::toAccountResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Account not found...!"));
    }





    // Delete Account
    @Override
    public void deleteByAccountNumber(String accountNumber) {
        Accounts accounts = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Account not found...!"));

        accountRepository.delete(accounts);
    }




    // Update Account
    @Override
    public AccountResponse updateByAccountNumber(String accountNumber, UpdateAccountRequest updateAccountRequest) {
        Accounts accounts = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Account not found...!"));

        accountMapper.toAccountPartially(updateAccountRequest, accounts);
        accounts = accountRepository.save(accounts);

        return accountMapper.toAccountResponse(accounts);
    }




    // Disable Account
    @Override
    public void disableAccount(String accountNumber) {
        Accounts account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Account not found...!"));

        account.setIsDeleted(true);
        accountRepository.save(account);
    }


}
