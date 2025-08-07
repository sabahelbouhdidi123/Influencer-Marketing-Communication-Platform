package com.example.InfluenceurMarque.serviceImpl;
import com.example.InfluenceurMarque.dto.SocialMediaDto;
import com.example.InfluenceurMarque.entity.SocialMedia;
import com.example.InfluenceurMarque.repository.InfluencerRepository;
import com.example.InfluenceurMarque.repository.SocialMediaRepository;
import com.example.InfluenceurMarque.service.SocialMediaService;
import com.example.InfluenceurMarque.transformer.SocialMediaTransformer;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@Data
@NoArgsConstructor
public class SocialMediaServiceImpl extends GenericServiceImpl<SocialMediaDto, SocialMedia> implements SocialMediaService {
    @Autowired
    private SocialMediaTransformer socialMediaTransformer;

    @Autowired
    private SocialMediaRepository socialMediaRepository;

    @Autowired
    private InfluencerRepository influencerRepository;
    @Override
    public SocialMediaDto update(SocialMediaDto newDTO, Long id) throws Exception {
        return socialMediaTransformer.fromEntityToDto(socialMediaRepository.findById(id)
                .map(socialMedia-> {
                    socialMedia.setLink(newDTO.getLink());
                    socialMedia.setPlatform(newDTO.getPlatform());
                    socialMedia.setInfluencer(influencerRepository.findById(newDTO.getInfluencerId()).get());
                    return socialMediaRepository.save(socialMedia);
                })
                .orElseGet(() -> {
                    newDTO.setId(id);
                    return socialMediaRepository.save(socialMediaTransformer.fromDtoToEntity(newDTO));
                })
        );
    }
}
