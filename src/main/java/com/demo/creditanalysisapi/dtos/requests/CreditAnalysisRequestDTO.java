package com.demo.creditanalysisapi.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreditAnalysisRequestDTO {

    private String cpf;
    private String fullLegalName;
    private Boolean useSocialName;
    private String fullSocialName;
    private String phone;
    private AddressRequestDTO address;
}