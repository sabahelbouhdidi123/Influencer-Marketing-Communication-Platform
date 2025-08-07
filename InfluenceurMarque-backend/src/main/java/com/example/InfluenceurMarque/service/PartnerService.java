package com.example.InfluenceurMarque.service;

import com.example.InfluenceurMarque.dto.PartnerDto;

public interface PartnerService extends GenericService<PartnerDto> {
    PartnerDto update(PartnerDto newDTO, Long id) throws Exception;
}
