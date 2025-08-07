package com.example.InfluenceurMarque.serviceImpl;
import com.example.InfluenceurMarque.dto.MessageDto;
import com.example.InfluenceurMarque.dto.UserProfileDto;
import com.example.InfluenceurMarque.entity.Message;
import com.example.InfluenceurMarque.entity.UserProfile;
import com.example.InfluenceurMarque.repository.MessageRepository;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.MessageService;
import com.example.InfluenceurMarque.transformer.MessageTransformer;
import com.example.InfluenceurMarque.transformer.UserProfileTransformer;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Data
@NoArgsConstructor
public class MessageServiceImpl extends GenericServiceImpl<MessageDto, Message> implements MessageService {
    @Autowired
    private MessageTransformer messageTransformer;

    @Autowired
    private UserProfileTransformer userProfileTransformer;

    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private UserProfileRepository userProfileRepository;
    @Override
    public MessageDto update(MessageDto newDTO, Long id) throws Exception {
        return messageTransformer.fromEntityToDto(messageRepository.findById(id)
                .map(message-> {
                    message.setSender(userProfileRepository.findById(newDTO.getSenderId()).get());
                    message.setText(newDTO.getText());
                    message.setRecipient(userProfileRepository.findById(newDTO.getRecipientId()).get());
                    message.setStatus(newDTO.getStatus());
                    return messageRepository.save(message);
                })
                .orElseGet(() -> {
                    newDTO.setId(id);
                    return messageRepository.save(messageTransformer.fromDtoToEntity(newDTO));
                })
        );
    }
    @Override
    public List<MessageDto> getAllMessagesForUser(UserProfile user) {
        return messageTransformer.fromEntityListToDtoList(messageRepository.findAllByUser(user));
    }
}
