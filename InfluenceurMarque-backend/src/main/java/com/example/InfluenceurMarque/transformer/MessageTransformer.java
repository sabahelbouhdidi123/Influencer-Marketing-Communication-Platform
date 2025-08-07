package com.example.InfluenceurMarque.transformer;

import com.example.InfluenceurMarque.dto.MessageDto;
import com.example.InfluenceurMarque.entity.Message;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Component
public class MessageTransformer implements Transformer<MessageDto, Message>{
    @Autowired
    private UserProfileRepository userProfileRepository;
    @Override
    public MessageDto fromEntityToDto(Message message) {
        return MessageDto.builder()
                .id(message.getId())
                .text(message.getText())
                .senderId(message.getSender().getId())
                .recipientId(message.getRecipient().getId())
                .status(message.getStatus())
                .sentAt(message.getSentAt())
                .build();
    }

    @Override
    public Message fromDtoToEntity(MessageDto messageDto) {
        return Message.builder()
                .id(messageDto.getId())
                .text(messageDto.getText())
                .sender(userProfileRepository.findById(messageDto.getSenderId()).get())
                .recipient(userProfileRepository.findById(messageDto.getRecipientId()).get())
                .status(messageDto.getStatus())
                .sentAt(messageDto.getSentAt())
                .build();
    }

    @Override
    public List<MessageDto> fromEntityListToDtoList(List<Message> messages) {
        List<MessageDto> messageDTOList = new ArrayList<>();

        for (Message message : messages) {
            messageDTOList.add(this.fromEntityToDto(message));
        }

        return messageDTOList;
    }

    @Override
    public List<Message> fromDtoListToEntityList(List<MessageDto> messageDtos) {
        List<Message> messageList = new ArrayList<>();

        for (MessageDto messageDto : messageDtos) {
            messageList.add(this.fromDtoToEntity(messageDto));
        }

        return messageList;
    }
}
