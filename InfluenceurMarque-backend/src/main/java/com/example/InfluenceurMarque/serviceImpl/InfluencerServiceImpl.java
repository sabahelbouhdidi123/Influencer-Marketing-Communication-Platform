package com.example.InfluenceurMarque.serviceImpl;
import com.example.InfluenceurMarque.dto.InfluencerDto;
import com.example.InfluenceurMarque.entity.Influencer;
import com.example.InfluenceurMarque.repository.InfluencerRepository;
import com.example.InfluenceurMarque.service.InfluencerService;
import com.example.InfluenceurMarque.transformer.ContractTransformer;
import com.example.InfluenceurMarque.transformer.InfluencerTransformer;
import com.example.InfluenceurMarque.transformer.MessageTransformer;
import com.example.InfluenceurMarque.transformer.SocialMediaTransformer;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@Data
@NoArgsConstructor
public class InfluencerServiceImpl extends GenericServiceImpl<InfluencerDto, Influencer> implements InfluencerService {
    @Autowired
    private InfluencerRepository influencerRepository;

    @Autowired
    private InfluencerTransformer influencerTransformer;

    @Autowired
    private MessageTransformer messageTransformer;

    @Autowired
    private ContractTransformer contractTransformer;

    @Autowired
    private SocialMediaTransformer socialMediaTransformer;

    @Override
    public InfluencerDto update(InfluencerDto newDTO, Long id) throws Exception {
        return influencerTransformer.fromEntityToDto(influencerRepository.findById(id)
                .map(influencer-> {
                    influencer.setName(newDTO.getName());
                    influencer.setEmail(newDTO.getEmail());
                    influencer.setDescription(newDTO.getDescription());
                    influencer.setPassword(newDTO.getPassword());
                    influencer.setUserType(newDTO.getUserType());
                    influencer.setProfilePicture(newDTO.getProfilePicture());
                    influencer.setCountry(newDTO.getCountry());
                    influencer.setCity(newDTO.getCity());
                    influencer.setReceivedMessages(messageTransformer.fromDtoListToEntityList(newDTO.getReceivedMessagesDto()));
                    influencer.setSentMessages(messageTransformer.fromDtoListToEntityList(newDTO.getSentMessagesDto()));
                    influencer.setContracts(contractTransformer.fromDtoListToEntityList(newDTO.getContractsDto()));
                    influencer.setSocialMedia(socialMediaTransformer.fromDtoListToEntityList(newDTO.getSocialMediaDto()));
                    return influencerRepository.save(influencer);
                })
                .orElseGet(() -> {
                    newDTO.setId(id);
                    return influencerRepository.save(influencerTransformer.fromDtoToEntity(newDTO));
                })
        );
    }
}
