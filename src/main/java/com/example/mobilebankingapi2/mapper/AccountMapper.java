package com.example.mobilebankingapi2.mapper;

import com.example.mobilebankingapi2.domain.Accounts;
import com.example.mobilebankingapi2.dto.AccountResponse;
import com.example.mobilebankingapi2.dto.CreateAccountRequest;
import com.example.mobilebankingapi2.dto.UpdateAccountRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    // Map from AccountRequest to Account
    Accounts toAccount(CreateAccountRequest createAccountRequest);
    AccountResponse toAccountResponse(Accounts accounts);



    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE )
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Accounts accounts);

}
