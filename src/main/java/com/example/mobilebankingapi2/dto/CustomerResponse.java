package com.example.mobilebankingapi2.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
        Integer id,
        String fullName,
        String gender,
        String email,
        String phoneNumber
) {
}
