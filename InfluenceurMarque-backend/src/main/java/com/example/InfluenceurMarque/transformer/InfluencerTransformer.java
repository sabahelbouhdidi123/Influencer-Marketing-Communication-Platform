package com.example.InfluenceurMarque.transformer;

import com.example.InfluenceurMarque.dto.InfluencerDto;
import com.example.InfluenceurMarque.dto.SocialMediaDto;
import com.example.InfluenceurMarque.entity.Influencer;
import com.example.InfluenceurMarque.entity.SocialMedia;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Component
public class InfluencerTransformer implements Transformer<InfluencerDto, Influencer>{

    @Autowired
    private SocialMediaTransformer socialMediaTransformer;

    @Autowired
    private MessageTransformer messageTransformer;

    @Autowired
    private ContractTransformer contractTransformer;

    @Override
    public InfluencerDto fromEntityToDto(Influencer influencer) {
        return InfluencerDto.builder()
                .id(influencer.getId())
                .name(influencer.getName())
                .email(influencer.getEmail())
                .description(influencer.getDescription())
                .password(influencer.getPassword())
                .profilePicture(influencer.getProfilePicture())
                .userType(influencer.getUserType())
                .country(influencer.getCountry())
                .city(influencer.getCity())
                .created_at(influencer.getCreated_at())
                .sentMessagesDto(messageTransformer.fromEntityListToDtoList(influencer.getSentMessages()))
                .ReceivedMessagesDto(messageTransformer.fromEntityListToDtoList(influencer.getReceivedMessages()))
                .socialMediaDto(socialMediaTransformer.fromEntityListToDtoList(influencer.getSocialMedia()))
                .contractsDto(contractTransformer.fromEntityListToDtoList(influencer.getContracts()))
                .build();
    }

    @Override
    public Influencer fromDtoToEntity(InfluencerDto influencerDto) {
        Influencer influencer = Influencer.builder()
                .id(influencerDto.getId())
                .name(influencerDto.getName())
                .email(influencerDto.getEmail())
                .description(influencerDto.getDescription())
                .password(influencerDto.getPassword())
                .profilePicture(influencerDto.getProfilePicture())
                .userType(influencerDto.getUserType())
                .country(influencerDto.getCountry())
                .city(influencerDto.getCity())
                .created_at(influencerDto.getCreated_at())
                .sentMessages(messageTransformer.fromDtoListToEntityList(influencerDto.getSentMessagesDto()))
                .ReceivedMessages(messageTransformer.fromDtoListToEntityList(influencerDto.getReceivedMessagesDto()))
                .contracts(contractTransformer.fromDtoListToEntityList(influencerDto.getContractsDto()))
                .build();

        if (influencerDto.getSocialMediaDto() != null) {
            List<SocialMedia> socialMediaList = new ArrayList<>();
            for (SocialMediaDto smDto : influencerDto.getSocialMediaDto()) {
                SocialMedia sm = new SocialMedia();
                sm.setPlatform(smDto.getPlatform());
                sm.setLink(smDto.getLink());
                sm.setInfluencer(influencer);
                socialMediaList.add(sm);
            }
            influencer.setSocialMedia(socialMediaList);
        }

        return influencer;
    }

    @Override
    public List<InfluencerDto> fromEntityListToDtoList(List<Influencer> influencers) {
        List<InfluencerDto> influencerDTOList = new ArrayList<>();

        for (Influencer influencer : influencers) {
            influencerDTOList.add(this.fromEntityToDto(influencer));
        }

        return influencerDTOList;
    }

    @Override
    public List<Influencer> fromDtoListToEntityList(List<InfluencerDto> influencerDtos) {
        List<Influencer> influencerList = new ArrayList<>();

        for (InfluencerDto influencerDto : influencerDtos) {
            influencerList.add(this.fromDtoToEntity(influencerDto));
        }

        return influencerList;
    }
}
