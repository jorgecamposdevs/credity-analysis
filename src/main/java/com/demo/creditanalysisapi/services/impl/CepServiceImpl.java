package com.demo.creditanalysisapi.services.impl;

import com.demo.creditanalysisapi.dtos.responses.CepResponseDTO;
import com.demo.creditanalysisapi.entities.CepLogEntities;
import com.demo.creditanalysisapi.exceptions.handlers.CreditAnalysisExceptions;
import com.demo.creditanalysisapi.repositories.CepLogRepository;
import com.demo.creditanalysisapi.services.CepService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;

@Service
@Slf4j
@RequiredArgsConstructor
public class CepServiceImpl implements CepService {

    private final CepLogRepository cepLogRepository;

    @Override
    public CepResponseDTO getCep(String cep) throws JsonProcessingException {
        try {
            CepResponseDTO response = WebClient.builder()
                    .baseUrl("https://viacep.com.br/ws")
                    .build()
                    .get()
                    .uri("/{cep}/json", cep)
                    .retrieve()
                    .bodyToMono(CepResponseDTO.class)
                    .block();

            if (response == null || response.getCep() == null) {
                log.error("postal code not found: {}", cep);
                throw new CreditAnalysisExceptions("error.not-found");
            }

            saveLogServiceCep(cep, "SUCCESS", "Query successfully executed", response);

            return response;

        } catch (Exception exception) {
            saveLogServiceCep(cep, "ERROR", exception.getMessage(), null);
            log.error("Error querying postal code {}: {}", cep, exception.getMessage());

            throw new CreditAnalysisExceptions("error.internal");
        }
    }

    private void saveLogServiceCep(String cep, String status, String message, CepResponseDTO cepResponseDTO) {

        CepLogEntities cepLogEntities = CepLogEntities.builder()
                    .cep(cep)
                    .status(status)
                    .message(message)
                    .responseJson(String.valueOf(cepResponseDTO))
                    .dataHora(Instant.now())
                    .build();

        log.info("postal code log saved successfully. cep={}, status={}, timestamp={}",
                cepLogEntities.getCep(),
                cepLogEntities.getStatus(),
                cepLogEntities.getDataHora());

        cepLogRepository.save(cepLogEntities);

    }
}