package com.example.mobilebankingapi2.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateCustomerRequest(
        String fullName,
        String gender,
        String remark
) {
}
