package com.demo.creditanalysisapi.controllers;

import com.demo.creditanalysisapi.dtos.requests.CreditAnalysisRequestDTO;
import com.demo.creditanalysisapi.facades.CreditAnalysisFacade;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
@Tag(name = "Credit Analysis", description = "Endpoints for credit analysis operations")
public class CreditAnalysisController {

    private final CreditAnalysisFacade creditAnalysisFacade;

    @Operation(
            summary = "Analyze credit request",
            description = "Receives customer data and performs credit analysis"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Credit analysis successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })

    @PostMapping("/credits-analysis")
    public ResponseEntity<Void> analyzeCredit(@RequestBody CreditAnalysisRequestDTO creditAnalysisRequestDTO) {
        creditAnalysisFacade.analyzeCredit(creditAnalysisRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}