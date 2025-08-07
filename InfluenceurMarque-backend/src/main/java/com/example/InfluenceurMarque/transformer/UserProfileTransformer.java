package com.example.InfluenceurMarque.transformer;

import com.example.InfluenceurMarque.dto.UserProfileDto;
import com.example.InfluenceurMarque.entity.UserProfile;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Component
public class UserProfileTransformer implements Transformer<UserProfileDto, UserProfile> {
    @Autowired
    private MessageTransformer messageTransformer;

    @Override
    public UserProfileDto fromEntityToDto(UserProfile userProfile) {
        return UserProfileDto.builder()
                .id(userProfile.getId())
                .name(userProfile.getName())
                .email(userProfile.getEmail())
                .description(userProfile.getDescription())
                .password(userProfile.getPassword())
                .profilePicture(userProfile.getProfilePicture())
                .userType(userProfile.getUserType())
                .country(userProfile.getCountry())
                .city(userProfile.getCity())
                .created_at(userProfile.getCreated_at())
                .sentMessagesDto(messageTransformer.fromEntityListToDtoList(userProfile.getSentMessages()))
                .ReceivedMessagesDto(messageTransformer.fromEntityListToDtoList(userProfile.getReceivedMessages()))
                .build();
    }

    @Override
    public UserProfile fromDtoToEntity(UserProfileDto userProfileDto) {
        return UserProfile.builder()
                .id(userProfileDto.getId())
                .name(userProfileDto.getName())
                .email(userProfileDto.getEmail())
                .description(userProfileDto.getDescription())
                .password(userProfileDto.getPassword())
                .profilePicture(userProfileDto.getProfilePicture())
                .userType(userProfileDto.getUserType())
                .country(userProfileDto.getCountry())
                .city(userProfileDto.getCity())
                .created_at(userProfileDto.getCreated_at())
                .sentMessages(messageTransformer.fromDtoListToEntityList(userProfileDto.getSentMessagesDto()))
                .ReceivedMessages(messageTransformer.fromDtoListToEntityList(userProfileDto.getReceivedMessagesDto()))
                .build();
    }

    @Override
    public List<UserProfileDto> fromEntityListToDtoList(List<UserProfile> userProfiles) {
        List<UserProfileDto> userProfileDtoList = new ArrayList<>();

        for (UserProfile userProfile : userProfiles) {
            userProfileDtoList.add(this.fromEntityToDto(userProfile));
        }

        return userProfileDtoList;
    }

    @Override
    public List<UserProfile> fromDtoListToEntityList(List<UserProfileDto> userProfileDtos) {
        List<UserProfile> userProfileList = new ArrayList<>();

        for (UserProfileDto userProfileDto : userProfileDtos) {
            userProfileList.add(this.fromDtoToEntity(userProfileDto));
        }

        return userProfileList;
    }
}
