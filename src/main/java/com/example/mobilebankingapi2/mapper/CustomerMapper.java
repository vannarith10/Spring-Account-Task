package com.example.mobilebankingapi2.mapper;

import com.example.mobilebankingapi2.domain.Customer;
import com.example.mobilebankingapi2.dto.CreateCustomerRequest;
import com.example.mobilebankingapi2.dto.CustomerResponse;
import com.example.mobilebankingapi2.dto.UpdateCustomerRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    // DTO -> Model
    // Model -> DTO
    // Return type is converted data
    // Parameter is source data


    // Mapping From Customer to CustomerResponse
    CustomerResponse fromCustomer(Customer customer);



    // Mapping From CustomerRequest to Customer
    Customer toCustomer(CreateCustomerRequest createCustomerRequest);



    // For update customer (Mapping from UpdateCustomerRequest to CustomerPartially)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCustomerPartially(UpdateCustomerRequest updateCustomerRequest, @MappingTarget Customer customer);

}
