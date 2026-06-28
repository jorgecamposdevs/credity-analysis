package com.demo.creditanalysisapi.controllers;

import com.demo.creditanalysisapi.dtos.responses.CepResponseDTO;
import com.demo.creditanalysisapi.services.CepService;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class CepController {

    private final CepService cepService;

    @Operation(
            summary = "Get address by CEP",
            description = "Returns address information by querying an external service using the provided CEP"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "CEP successfully found",
                    content = @Content(schema = @Schema(implementation = CepResponseDTO.class))),

            @ApiResponse(responseCode = "400", description = "Invalid CEP format"),
            @ApiResponse(responseCode = "404", description = "CEP not found"),
            @ApiResponse(responseCode = "502", description = "External CEP service error"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })

    @GetMapping("/cep/{cep}")
    public CepResponseDTO getCep(@PathVariable String cep) throws JsonProcessingException {
        return cepService.getCep(cep);
    }
}