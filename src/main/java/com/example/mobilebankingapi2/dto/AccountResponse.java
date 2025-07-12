package com.example.mobilebankingapi2.dto;


public record AccountResponse(
    String accountNumber,
    String accountCurrency,
    Double balance
) {
}
