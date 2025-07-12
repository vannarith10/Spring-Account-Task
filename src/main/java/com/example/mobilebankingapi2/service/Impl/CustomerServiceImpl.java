package com.example.mobilebankingapi2.service.Impl;

import com.example.mobilebankingapi2.domain.Customer;
import com.example.mobilebankingapi2.dto.CreateCustomerRequest;
import com.example.mobilebankingapi2.dto.CustomerResponse;
import com.example.mobilebankingapi2.dto.UpdateCustomerRequest;
import com.example.mobilebankingapi2.mapper.CustomerMapper;
import com.example.mobilebankingapi2.repository.CustomerRepository;
import com.example.mobilebankingapi2.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service //To create bean, bean service
@RequiredArgsConstructor // Inject
@Slf4j // To generate Log factory
public class CustomerServiceImpl implements CustomerService {


    private final CustomerRepository customerRepository; // It is required dependency, so we need to add annotation to inject
    private final CustomerMapper customerMapper;





    // Insert Customer
    @Override
    public CustomerResponse createNewCustomer(CreateCustomerRequest createCustomerRequest) {

        // Validation Email
        if(customerRepository.existsByEmail(createCustomerRequest.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already exists...!");
        }
        // Validation Phone number
        if(customerRepository.existsByPhoneNumber(createCustomerRequest.phoneNumber())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Phone number already exists...!");
        }


        // This is Domain
        Customer customer = new Customer();

        customer.setFullName(createCustomerRequest.fullName());
        customer.setGender(createCustomerRequest.gender());
        customer.setRemark(createCustomerRequest.remark());
        customer.setStatus(false);
        customer.setAccounts(new ArrayList<>());

        // If phone number and email pass the validation, set theme
        customer.setEmail(createCustomerRequest.email());
        customer.setPhoneNumber(createCustomerRequest.phoneNumber());


        log.info("Customer before saving: {}", customer.getId());

        customerRepository.save(customer);

        log.info("Customer after saving: {}", customer.getId());


        // Transfer from Domain to DTO
        return customerMapper.fromCustomer(customerMapper.toCustomer(createCustomerRequest));
    }






    // Find All
    @Override
    public List<CustomerResponse> findAll() {

        List<Customer> customers = customerRepository.findAll();

        return customers.stream().map(customerMapper::fromCustomer).toList();
    }






    // Find By Phone Number
    @Override
    public CustomerResponse findByPhoneNumber(String phoneNumber) {
        return customerRepository.findByPhoneNumber(phoneNumber)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer not found...!"));
    }






    // Find By Email
    @Override
    public CustomerResponse findByEmail(String email) {
        return customerRepository.findByEmail(email)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found...!"));
    }






    // Update By Phone Number
    @Override
    public CustomerResponse updateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest) {

        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer by phone number is not found...!"));


        customerMapper.toCustomerPartially(updateCustomerRequest, customer);
        customer = customerRepository.save(customer);
        return customerMapper.fromCustomer(customer);
    }






    // Delete by Phone Number
    @Override
    public void deleteByPhoneNumber(String phoneNumber) {
        Customer customer;
        customer = customerRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer by phone number is not found...!"));

        customerRepository.delete(customer);
    }





    // Find by Customer ID
    @Override
    public CustomerResponse findById(Integer id) {
        return customerRepository.findById(id)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer not found...!"));
    }
}
