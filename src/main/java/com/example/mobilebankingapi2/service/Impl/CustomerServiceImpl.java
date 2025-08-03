package com.example.mobilebankingapi2.service.Impl;

import com.example.mobilebankingapi2.domain.Customer;
import com.example.mobilebankingapi2.domain.CustomerSegment;
import com.example.mobilebankingapi2.domain.KYC;
import com.example.mobilebankingapi2.dto.CreateCustomerRequest;
import com.example.mobilebankingapi2.dto.CustomerResponse;
import com.example.mobilebankingapi2.dto.UpdateCustomerRequest;
import com.example.mobilebankingapi2.mapper.CustomerMapper;
import com.example.mobilebankingapi2.repository.CustomerRepository;
import com.example.mobilebankingapi2.repository.CustomerSegmentRepository;
import com.example.mobilebankingapi2.repository.KYCRepository;
import com.example.mobilebankingapi2.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
    private final KYCRepository kycRepository;
    private final CustomerSegmentRepository customerSegmentRepository;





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

        // Validation National Card ID
        if(kycRepository.existsByNationalCardId(createCustomerRequest.nationalCardId())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "National card id already exists...!");
        }


        // Validation Customer Segment
        CustomerSegment customerSegment = customerSegmentRepository
                .findBySegment(createCustomerRequest.customerSegment())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Customer segment not found..."));



        // This is Domain
        Customer customer = customerMapper.toCustomer(createCustomerRequest);

        customer.setFullName(createCustomerRequest.fullName());
        customer.setGender(createCustomerRequest.gender());
        customer.setRemark(createCustomerRequest.remark());
        customer.setAccounts(new ArrayList<>());
        customer.setIsDeleted(false);

        // If phone number and email pass the validation, set theme
        customer.setEmail(createCustomerRequest.email());
        customer.setPhoneNumber(createCustomerRequest.phoneNumber());


        // Auto generate KYC
        KYC kyc = new KYC();
        kyc.setCustomer(customer);
        kyc.setNationalCardId(createCustomerRequest.nationalCardId());
        kyc.setIsVerified(false);
        kyc.setIsDeleted(false);

        customer.setKyc(kyc);
        customer.setDob(createCustomerRequest.dob());
        customer.setCustomerSegment(customerSegment);


        log.info("Customer before saving: {}", customer.getId());

        Customer saveCustomer = customerRepository.save(customer);

        log.info("Customer after saving: {}", customer.getId());


        // Transfer from Domain to DTO
        return customerMapper.fromCustomer(saveCustomer);
    }






    // Find All
    @Override
    public List<CustomerResponse> findAll() {

        List<Customer> customers = customerRepository.findAllByIsDeletedFalse();

        return customers.stream().map(customerMapper::fromCustomer).toList();
    }






    // Find By Phone Number
    @Override
    public CustomerResponse findByPhoneNumber(String phoneNumber) {
        return customerRepository.findByPhoneNumberAndIsDeletedFalse(phoneNumber)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer not found...!"));
    }




    // Find By Email
    @Override
    public CustomerResponse findByEmail(String email) {
        return customerRepository.findByEmailAndIsDeletedFalse(email)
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





    @Transactional
    @Override
    public void disableByPhoneNumber(String phoneNumber) {
        if(!customerRepository.isExistsByPhoneNumber(phoneNumber)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Customer not found...!");
        }

        customerRepository.disableByPhoneNumber(phoneNumber);
    }
}
