package com.example.mobilebankingapi2.service.Impl;

import com.example.mobilebankingapi2.domain.AccountType;
import com.example.mobilebankingapi2.domain.Accounts;
import com.example.mobilebankingapi2.domain.Customer;
import com.example.mobilebankingapi2.dto.AccountResponse;
import com.example.mobilebankingapi2.dto.CreateAccountRequest;
import com.example.mobilebankingapi2.dto.UpdateAccountRequest;
import com.example.mobilebankingapi2.mapper.AccountMapper;
import com.example.mobilebankingapi2.repository.AccountRepository;
import com.example.mobilebankingapi2.repository.AccountTypeRepository;
import com.example.mobilebankingapi2.repository.CustomerRepository;
import com.example.mobilebankingapi2.service.AccountService;
import com.example.mobilebankingapi2.util.CurrencyUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;

import static java.math.BigDecimal.TEN;


@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;
    private final AccountTypeRepository accountTypeRepository;


    // Create Account
    @Override
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest) {

        // Validation balance for creating new Account
        switch (createAccountRequest.accountCurrency()){
            case "DOLLAR":
                if(createAccountRequest.balance().compareTo(BigDecimal.TEN) < 0){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Invalid amount of balance (USD)");
                }
                break;
                case "RIEL":
                    if(createAccountRequest.balance().compareTo(BigDecimal.valueOf(40000)) < 0){
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                "Invalid amount of balance (KHR)");
                    }
                    break;
                default:
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Invalid account currency");
        }


        // Validation if this Customer is already has an Account
        if(accountRepository.existsByCustomerId(createAccountRequest.customerId())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "An Account with this Customer ID is already exist...!");
        }


        // Create object of Domain (Account)
        Accounts account = accountMapper.toAccount(createAccountRequest);


        // Get Customer
        Customer customer = customerRepository.findById(createAccountRequest.customerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        account.setCustomer(customer);


        // Get AccountType
        AccountType accountType = accountTypeRepository.findByType(createAccountRequest.accountType())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account type not found"));
        account.setAccountType(accountType);



        // Set all values
        account.setIsDeleted(false);
        account.setIsHide(false);
        account.setAccountCurrency(createAccountRequest.accountCurrency());
        account.setAccountName(createAccountRequest.accountName());
        account.setBalance(createAccountRequest.balance());



        // Set Account Over Limit
        if (account.getCustomer().getCustomerSegment().getSegment().equals("REGULAR")){
            account.setOverLimit(BigDecimal.valueOf(5000));
        }else if(account.getCustomer().getCustomerSegment().getSegment().equals("SILVER")){
            account.setOverLimit(BigDecimal.valueOf(50000));
        }else{
            account.setOverLimit(BigDecimal.valueOf(100000));
        }


        // Set Account Number
        String random;
        do {
            random = String.format("%09d", new SecureRandom().nextInt(1_000_000_000));
        } while (accountRepository.existsByAccountNumber(random));
        account.setAccountNumber(random);


        Accounts save = accountRepository.save(account);

        // Function as AccountResponse, but the values we work above is from CreateAccountRequest
        // So we need to Map to AccountResponse to return
        return accountMapper.toAccountResponse(save);
    }




    // Get All Accounts
    @Override
    public List<AccountResponse> findAll() {
        List<Accounts> accounts = accountRepository.findAll();
        return  accounts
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
                        String.format("Account with this account number %s is not found", accountNumber)));
    }




    // Find Account By CustomerId
    @Override
    public AccountResponse findByCustomerId(Integer customerId) {
        return accountRepository.findByCustomerId(customerId)
                .map(accountMapper::toAccountResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        String.format("Account with this Customer ID %s is not found...", customerId)));
    }





    // Delete Account
    @Override
    public void deleteByAccountNumber(String accountNumber) {
        Accounts accounts = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        String.format("Account with this account number %s is not found.", accountNumber)));

        accountRepository.delete(accounts);
    }




    // Update Account
    @Override
    public AccountResponse updateByAccountNumber(String accountNumber, UpdateAccountRequest updateAccountRequest) {
        Accounts accounts = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        String.format("Account with this account number %s is not found...", accountNumber)));

        accountMapper.toAccountPartially(updateAccountRequest, accounts);
        accounts = accountRepository.save(accounts);

        return accountMapper.toAccountResponse(accounts);
    }




    // Disable Account
    @Override
    public void disableAccount(String accountNumber) {
        Accounts account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        String.format("Account with this account number %s is not found...", accountNumber)));

        account.setIsDeleted(true);
        accountRepository.save(account);
    }

}
