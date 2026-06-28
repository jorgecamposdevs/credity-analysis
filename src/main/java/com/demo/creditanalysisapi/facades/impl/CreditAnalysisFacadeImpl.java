package com.demo.creditanalysisapi.facades.impl;

import com.demo.creditanalysisapi.dtos.requests.CreditAnalysisRequestDTO;
import com.demo.creditanalysisapi.facades.CreditAnalysisFacade;
import com.demo.creditanalysisapi.mappers.CreditAnalysisMapper;
import com.demo.creditanalysisapi.services.CreditAnalysisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CreditAnalysisFacadeImpl implements CreditAnalysisFacade {

    private final CreditAnalysisService creditAnalysisService;

    private final CreditAnalysisMapper creditAnalysisMapper;

    @Override
    public void analyzeCredit(CreditAnalysisRequestDTO creditAnalysisRequestDTO) {
        creditAnalysisService.analyzeCredit(creditAnalysisMapper.convertDtoToEntity(creditAnalysisRequestDTO));
    }
}