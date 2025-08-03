package com.example.mobilebankingapi2.controller;

import com.example.mobilebankingapi2.service.KYCService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kyc")
@RequiredArgsConstructor
public class KYCController {

    private final KYCService kycService;

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/verify/{kycId}")
    void verifyKycByKycId(@PathVariable Integer kycId) {
        kycService.verifyKycByKycId(kycId);
    }
}
