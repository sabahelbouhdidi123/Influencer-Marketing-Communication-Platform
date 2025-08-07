package com.example.InfluenceurMarque.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Message {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String text;

    @ManyToOne
    @JoinColumn(name="idSender")
    private UserProfile sender;

    @ManyToOne
    @JoinColumn(name="idRecipient")
    private UserProfile recipient;


    @Enumerated(EnumType.STRING)
    private MessageStatus status;

    private LocalDateTime sentAt;

    public enum MessageStatus {
        READ,
        UNREAD
    }

}
