package com.example.InfluenceurMarque.service;

import com.example.InfluenceurMarque.dto.MessageDto;
import com.example.InfluenceurMarque.entity.UserProfile;

import java.util.List;

public interface MessageService extends GenericService<MessageDto> {
    MessageDto update(MessageDto newDTO, Long id) throws Exception;
    List<MessageDto> getAllMessagesForUser(UserProfile user);
}
