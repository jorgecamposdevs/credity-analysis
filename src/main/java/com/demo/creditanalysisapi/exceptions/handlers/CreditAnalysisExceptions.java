package com.demo.creditanalysisapi.exceptions.handlers;

public class CreditAnalysisExceptions extends RuntimeException{

    public CreditAnalysisExceptions(String message) {
        super(message);
    }

    public CreditAnalysisExceptions(String message, Throwable cause) {
        super(message, cause);
    }
}