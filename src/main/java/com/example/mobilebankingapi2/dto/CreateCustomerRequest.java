package com.example.mobilebankingapi2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateCustomerRequest(
        @NotBlank(message = "Full Name is required...!")
        String fullName,

        @NotBlank(message = "Gender is required...!")
        String gender,

        @NotNull(message = "Date of birth is required..!")
        LocalDate dob,


        String email,
        String phoneNumber,
        String remark,


        @NotBlank(message = "ID card number is required...!")
        String nationalCardId,

        String customerSegment
) {
}
