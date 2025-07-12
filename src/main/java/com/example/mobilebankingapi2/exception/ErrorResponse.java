package com.example.mobilebankingapi2.exception;

import lombok.Builder;

import java.time.LocalDateTime;


@Builder
public record ErrorResponse<T>(
        String message,
        Integer status,
        LocalDateTime timeStamp,
        T details
) {
}
