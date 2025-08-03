package com.example.mobilebankingapi2.service.Impl;

import com.example.mobilebankingapi2.domain.KYC;
import com.example.mobilebankingapi2.repository.KYCRepository;
import com.example.mobilebankingapi2.service.KYCService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class KYCServiceImpl implements KYCService {

    final private KYCRepository kycRepository;

    @Transactional
    @Override
    public void verifyKycByKycId(Integer id) {
        if(!kycRepository.existsByKycId(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "KYC not found...!");
        }
        kycRepository.verifyById(id);
    }
}
