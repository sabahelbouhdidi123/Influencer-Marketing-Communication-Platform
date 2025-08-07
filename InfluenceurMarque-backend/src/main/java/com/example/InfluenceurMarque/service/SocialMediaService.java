package com.example.InfluenceurMarque.service;

import com.example.InfluenceurMarque.dto.SocialMediaDto;

public interface SocialMediaService extends GenericService<SocialMediaDto> {
    SocialMediaDto update(SocialMediaDto newDTO, Long id) throws Exception;
}
