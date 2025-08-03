package com.example.mobilebankingapi2.dto;


import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AccountResponse(
        String accountName,
        String accountNumber,
        String accountCurrency,
        String accountType,
        BigDecimal balance,
        boolean isHide,
        BigDecimal overLimit
) {
}
