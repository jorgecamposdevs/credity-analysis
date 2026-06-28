package com.demo.creditanalysisapi.mappers;

import com.demo.creditanalysisapi.dtos.requests.AddressRequestDTO;
import com.demo.creditanalysisapi.dtos.requests.CreditAnalysisRequestDTO;
import com.demo.creditanalysisapi.entities.AddressEntity;
import com.demo.creditanalysisapi.entities.CreditAnalysisEntity;
import org.springframework.stereotype.Component;

@Component
public class CreditAnalysisMapper {

    public CreditAnalysisEntity convertDtoToEntity(CreditAnalysisRequestDTO creditAnalysisRequestDTO) {


        if (Boolean.TRUE.equals(creditAnalysisRequestDTO.getUseSocialName())
                && (creditAnalysisRequestDTO.getFullSocialName() == null
                || creditAnalysisRequestDTO.getFullSocialName().isBlank())) {

            throw new RuntimeException(
                    "O nome social deve ser informado quando o uso de nome social for selecionado."
            );
        }

        return  CreditAnalysisEntity.builder()
                .cpf(creditAnalysisRequestDTO.getCpf())
                .fullLegalName(creditAnalysisRequestDTO.getFullLegalName())
                .useSocialName(creditAnalysisRequestDTO.getUseSocialName())
                .phone(creditAnalysisRequestDTO.getPhone())
                .address(convertAddress(creditAnalysisRequestDTO.getAddress()))
                .build();
    }

    private AddressEntity convertAddress(AddressRequestDTO addressRequestDTO) {

        if (addressRequestDTO == null) {
            throw new RuntimeException("Endereço é obrigatório");
        }

        return AddressEntity.builder()
                .postalCode(addressRequestDTO.getPostalCode())
                .street(addressRequestDTO.getStreet())
                .number(addressRequestDTO.getNumber())
                .complement(addressRequestDTO.getComplement())
                .neighborhood(addressRequestDTO.getNeighborhood())
                .city(addressRequestDTO.getCity())
                .state(addressRequestDTO.getState())
                .country(addressRequestDTO.getCountry())
                .build();
    }
}