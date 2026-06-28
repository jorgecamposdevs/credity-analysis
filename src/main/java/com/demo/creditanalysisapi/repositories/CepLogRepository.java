package com.demo.creditanalysisapi.repositories;

import com.demo.creditanalysisapi.entities.CepLogEntities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CepLogRepository extends JpaRepository<CepLogEntities, Long> {
}