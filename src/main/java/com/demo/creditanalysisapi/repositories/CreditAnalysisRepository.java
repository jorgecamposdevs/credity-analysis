package com.demo.creditanalysisapi.repositories;

import com.demo.creditanalysisapi.entities.CreditAnalysisEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditAnalysisRepository extends JpaRepository<CreditAnalysisEntity, Long> {
}