package com.example.InfluenceurMarque.service;

import com.example.InfluenceurMarque.dto.InfluencerDto;

public interface InfluencerService extends GenericService<InfluencerDto> {
    InfluencerDto update(InfluencerDto newDTO, Long id) throws Exception;
}
