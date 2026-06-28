package com.demo.creditanalysisapi.facades;

import com.demo.creditanalysisapi.dtos.requests.CreditAnalysisRequestDTO;

public interface CreditAnalysisFacade {

    void analyzeCredit(CreditAnalysisRequestDTO creditAnalysisRequestDTO);
}