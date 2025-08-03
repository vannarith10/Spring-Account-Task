package com.example.mobilebankingapi2.mapper;

import com.example.mobilebankingapi2.domain.Accounts;
import com.example.mobilebankingapi2.dto.AccountResponse;
import com.example.mobilebankingapi2.dto.CreateAccountRequest;
import com.example.mobilebankingapi2.dto.UpdateAccountRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    // Map from AccountRequest to Account
    @Mapping(target = "accountCurrency", ignore = true)
    @Mapping(target = "accountType", ignore = true)
    Accounts toAccount(CreateAccountRequest createAccountRequest);

    @Mapping(source = "accountType.type", target = "accountType") // To map from object to String, because in AccountResponse we use AccountType as String (accountType has its type as AccountType not String)
    AccountResponse toAccountResponse(Accounts accounts);






    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE )
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Accounts accounts);

}
