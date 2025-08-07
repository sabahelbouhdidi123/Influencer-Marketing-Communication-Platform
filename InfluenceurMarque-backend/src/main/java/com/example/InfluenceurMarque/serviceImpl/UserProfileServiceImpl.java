package com.example.InfluenceurMarque.serviceImpl;

import com.example.InfluenceurMarque.dto.UserProfileDto;
import com.example.InfluenceurMarque.entity.UserProfile;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.UserProfileService;
import com.example.InfluenceurMarque.transformer.MessageTransformer;
import com.example.InfluenceurMarque.transformer.UserProfileTransformer;
import jakarta.persistence.EntityNotFoundException;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Data
@NoArgsConstructor
public class UserProfileServiceImpl extends GenericServiceImpl<UserProfileDto, UserProfile> implements UserProfileService {
    @Autowired
    private UserProfileRepository userProfileRepository;
    @Autowired
    private UserProfileTransformer userProfileTransformer;
    @Autowired
    private MessageTransformer messageTransformer;
    @Override
    public UserProfileDto update(UserProfileDto newDTO, Long id) throws Exception {
        return userProfileTransformer.fromEntityToDto(userProfileRepository.findById(id)
                .map(userProfile-> {
                    userProfile.setName(newDTO.getName());
                    userProfile.setEmail(newDTO.getEmail());
                    userProfile.setDescription(newDTO.getDescription());
                    userProfile.setPassword(newDTO.getPassword());
                    userProfile.setUserType(newDTO.getUserType());
                    userProfile.setCountry(newDTO.getCountry());
                    userProfile.setCity(newDTO.getCity());
                    userProfile.setProfilePicture(newDTO.getProfilePicture());
                    userProfile.setReceivedMessages(messageTransformer.fromDtoListToEntityList(newDTO.getReceivedMessagesDto()));
                    userProfile.setSentMessages(messageTransformer.fromDtoListToEntityList(newDTO.getSentMessagesDto()));
                    return userProfileRepository.save(userProfile);
                })
                .orElseGet(() -> {
                    newDTO.setId(id);
                    return userProfileRepository.save(userProfileTransformer.fromDtoToEntity(newDTO));
                })
        );
    }

    @Override
    public UserProfileDto getCurrentUserProfile(String mail) throws Exception {
        UserProfile userProfile = userProfileRepository.findUserProfileByEmail(mail);
        if (userProfile != null) {
            return userProfileTransformer.fromEntityToDto(userProfile);
        } else {
            throw new EntityNotFoundException("Admin not found for email: " + mail);
        }

    }
}
