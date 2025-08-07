package com.example.InfluenceurMarque.dto;
import com.example.InfluenceurMarque.entity.UserProfile;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileDto {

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
    private UserProfile.UserType userType;

    private List<MessageDto> sentMessagesDto;

    private List<MessageDto> ReceivedMessagesDto;
    private List<ContractDto> contractsDto;

}
