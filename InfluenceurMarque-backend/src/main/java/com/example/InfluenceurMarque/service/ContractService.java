package com.example.InfluenceurMarque.service;

import com.example.InfluenceurMarque.dto.ContractDto;

import java.util.List;

public interface ContractService extends GenericService<ContractDto> {
    ContractDto update(ContractDto newDTO, Long id) throws Exception;
    List<ContractDto> getContractsByUserId(Long userId) throws Exception;
}