package com.example.mobilebankingapi2.controller;

import com.example.mobilebankingapi2.domain.Customer;
import com.example.mobilebankingapi2.dto.CreateCustomerRequest;
import com.example.mobilebankingapi2.dto.CustomerResponse;
import com.example.mobilebankingapi2.dto.UpdateCustomerRequest;
import com.example.mobilebankingapi2.service.CustomerService;
import com.example.mobilebankingapi2.service.Impl.CustomerServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    // This is a dependency
    private final CustomerService customerService; // Service is a dependency of Controller
    private final CustomerServiceImpl customerServiceImpl;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CustomerResponse createNew(@Valid @RequestBody CreateCustomerRequest createCustomerRequest) {
        return customerService.createNewCustomer(createCustomerRequest);
    }




    @GetMapping
    public List<CustomerResponse> findAll(){
        return customerService.findAll();
    }





    @GetMapping("/phone/{phoneNumber}") // Use the same name as PathVariable (ex: phoneNumber)
    public CustomerResponse findByPhoneNumber(@PathVariable String phoneNumber) {
        return customerService.findByPhoneNumber(phoneNumber);
    }




    @GetMapping("/email/{email}")
    public CustomerResponse findByEmail(@PathVariable String email) {
        return customerService.findByEmail(email);
    }



    @GetMapping("/id/{id}")
    public CustomerResponse findById(@PathVariable Integer id) {
        return customerService.findById(id);
    }




    @PatchMapping("/update/{phoneNumber}")
    public CustomerResponse updateCustomer(@PathVariable String phoneNumber, @RequestBody UpdateCustomerRequest updateCustomerRequest) {
        return customerService.updateByPhoneNumber(phoneNumber, updateCustomerRequest);
    }




    @ResponseStatus(HttpStatus.NO_CONTENT) // When delete success it shows 201,
    // but we want to see 204 that means "no content" so we use @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/delete/{phoneNumber}")
    public void deleteCustomer(@PathVariable String phoneNumber) {
        customerService.deleteByPhoneNumber(phoneNumber);
    }



    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/disable/{phoneNumber}")
    public void disableByPhoneNumber(@PathVariable String phoneNumber) {
        customerServiceImpl.disableByPhoneNumber(phoneNumber);
    }

}
