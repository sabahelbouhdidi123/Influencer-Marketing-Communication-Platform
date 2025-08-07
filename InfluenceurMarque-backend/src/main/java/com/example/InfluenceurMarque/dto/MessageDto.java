package com.example.InfluenceurMarque.dto;

import com.example.InfluenceurMarque.entity.Message;
import com.example.InfluenceurMarque.entity.UserProfile;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageDto {
    private Long id;
    private String text;
    private Long senderId;
    private Long recipientId;
    @Enumerated(EnumType.STRING)
    private Message.MessageStatus status;

    private LocalDateTime sentAt;
}
