package com.demo.creditanalysisapi.services.impl;

import com.demo.creditanalysisapi.entities.CreditAnalysisEntity;
import com.demo.creditanalysisapi.repositories.CreditAnalysisRepository;
import com.demo.creditanalysisapi.services.CreditAnalysisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CreditAnalysisServiceImpl implements CreditAnalysisService {

    private final CreditAnalysisRepository creditAnalysisRepository;

    @Override
    public CreditAnalysisEntity analyzeCredit(CreditAnalysisEntity creditAnalysisEntity) {
        log.info("analyze credit :: payload: {}", creditAnalysisEntity);
        return creditAnalysisRepository.save(creditAnalysisEntity);
    }
}