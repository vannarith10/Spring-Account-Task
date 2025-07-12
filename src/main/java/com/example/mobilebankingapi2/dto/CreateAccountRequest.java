package com.example.mobilebankingapi2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateAccountRequest(
        @NotNull(message = "Customer id is required...!")
        Integer id,

        @NotBlank(message = "Account currency is required...!")
        String accountCurrency
) {

}
