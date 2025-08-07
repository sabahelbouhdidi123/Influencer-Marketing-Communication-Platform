package com.example.InfluenceurMarque.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "user", discriminatorType = DiscriminatorType.STRING)
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String description;
    private String password;
    private String profilePicture;
    private String name;
    private String country;
    private String city;
    private LocalDateTime created_at;
    @Enumerated(EnumType.STRING)
    private UserType userType;

    @OneToMany(mappedBy = "sender")
    private List<Message> sentMessages;

    @OneToMany(mappedBy = "recipient")
    private List<Message> ReceivedMessages;


    public enum UserType {
        INFLUENCER, PARTNER, ADMIN
    }


}
