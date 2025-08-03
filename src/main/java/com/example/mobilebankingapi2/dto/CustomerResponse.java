package com.example.mobilebankingapi2.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
        Integer id,
        String fullName,
        String gender,
        String nationalIdCardNumber,
        String segment,
        String email,
        String phoneNumber,
        Boolean isDeleted,
        Boolean status
) {
}
