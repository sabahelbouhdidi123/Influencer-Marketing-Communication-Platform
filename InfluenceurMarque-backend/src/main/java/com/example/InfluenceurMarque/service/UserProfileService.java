package com.example.InfluenceurMarque.service;

import com.example.InfluenceurMarque.dto.UserProfileDto;

public interface UserProfileService extends GenericService<UserProfileDto> {
    UserProfileDto update(UserProfileDto newDTO, Long id) throws Exception;
    UserProfileDto getCurrentUserProfile(String mail) throws Exception;
}
