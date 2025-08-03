package com.example.mobilebankingapi2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotNull(message = "Customer id is required...!")
        Integer customerId,

        @NotBlank(message = "Account name is required..!")
        String accountName,

        @NotBlank(message = "Account currency is required...!")
        String accountCurrency,


        String accountType,

        @NotNull
        BigDecimal balance
) {

}
