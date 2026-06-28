package com.demo.creditanalysisapi.services;

import com.demo.creditanalysisapi.dtos.responses.CepResponseDTO;
import com.fasterxml.jackson.core.JsonProcessingException;

public interface CepService {

    CepResponseDTO getCep(String cep) throws JsonProcessingException;
}