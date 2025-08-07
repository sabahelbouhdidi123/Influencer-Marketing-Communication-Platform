package com.example.InfluenceurMarque.transformer;

import com.example.InfluenceurMarque.dto.SocialMediaDto;
import com.example.InfluenceurMarque.entity.SocialMedia;
import com.example.InfluenceurMarque.repository.InfluencerRepository;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Component
public class SocialMediaTransformer implements Transformer<SocialMediaDto, SocialMedia>{
    @Autowired
    private InfluencerRepository influencerRepository;
    @Override
    public SocialMediaDto fromEntityToDto(SocialMedia socialMedia) {
        return SocialMediaDto.builder()
                .id(socialMedia.getIdSocialMedia())
                .link(socialMedia.getLink())
                .platform(socialMedia.getPlatform())
                .influencerId(socialMedia.getInfluencer().getId())
                .build();
    }

    @Override
    public SocialMedia fromDtoToEntity(SocialMediaDto socialMediaDto) {
        return SocialMedia.builder()
                .idSocialMedia(socialMediaDto.getId())
                .link(socialMediaDto.getLink())
                .platform(socialMediaDto.getPlatform())
                .influencer(influencerRepository.findById(socialMediaDto.getInfluencerId()).get())
                .build();
    }

    @Override
    public List<SocialMediaDto> fromEntityListToDtoList(List<SocialMedia> socialMedia) {
        List<SocialMediaDto> socialMediaDtoList = new ArrayList<>();

        for (SocialMedia socialMedia1 : socialMedia) {
            socialMediaDtoList.add(this.fromEntityToDto(socialMedia1));
        }

        return socialMediaDtoList;
    }

    @Override
    public List<SocialMedia> fromDtoListToEntityList(List<SocialMediaDto> socialMediaDtos) {
        List<SocialMedia> socialMediaList = new ArrayList<>();

        for (SocialMediaDto socialMediaDto : socialMediaDtos) {
            socialMediaList.add(this.fromDtoToEntity(socialMediaDto));
        }

        return socialMediaList;
    }
}
