package com.demo.creditanalysisapi.services;

import com.demo.creditanalysisapi.entities.CreditAnalysisEntity;

public interface CreditAnalysisService {

    CreditAnalysisEntity analyzeCredit(CreditAnalysisEntity creditAnalysisEntity);
}