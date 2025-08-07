package com.example.InfluenceurMarque.serviceImpl;
import com.example.InfluenceurMarque.dto.PartnerDto;
import com.example.InfluenceurMarque.entity.Partner;
import com.example.InfluenceurMarque.repository.PartnerRepository;
import com.example.InfluenceurMarque.service.PartnerService;
import com.example.InfluenceurMarque.transformer.ContractTransformer;
import com.example.InfluenceurMarque.transformer.MessageTransformer;
import com.example.InfluenceurMarque.transformer.PartnerTransformer;
import com.example.InfluenceurMarque.transformer.ProjectTransformer;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@Data
@NoArgsConstructor
public class PartnerServiceImpl extends GenericServiceImpl<PartnerDto, Partner> implements PartnerService {
    @Autowired
    private PartnerRepository partnerRepository;
    @Autowired
    private PartnerTransformer partnerTransformer;
    @Autowired
    private MessageTransformer messageTransformer;

    @Autowired
    private ContractTransformer contractTransformer;
    @Autowired
    private ProjectTransformer projectTransformer;
    @Override
    public PartnerDto update(PartnerDto newDTO, Long id) throws Exception {
        return partnerTransformer.fromEntityToDto(partnerRepository.findById(id)
                .map(partner-> {
                    partner.setName(newDTO.getName());
                    partner.setEmail(newDTO.getEmail());
                    partner.setDescription(newDTO.getDescription());
                    partner.setPassword(newDTO.getPassword());
                    partner.setUserType(newDTO.getUserType());
                    partner.setCountry(newDTO.getCountry());
                    partner.setCity(newDTO.getCity());
                    partner.setProfilePicture(newDTO.getProfilePicture());
                    partner.setReceivedMessages(messageTransformer.fromDtoListToEntityList(newDTO.getReceivedMessagesDto()));
                    partner.setSentMessages(messageTransformer.fromDtoListToEntityList(newDTO.getSentMessagesDto()));
                    partner.setContracts(contractTransformer.fromDtoListToEntityList(newDTO.getContractsDto()));
                    partner.setProjects(projectTransformer.fromDtoListToEntityList(newDTO.getProjectsDto()));
                    return partnerRepository.save(partner);
                })
                .orElseGet(() -> {
                    newDTO.setId(id);
                    return partnerRepository.save(partnerTransformer.fromDtoToEntity(newDTO));
                })
        );
    }
}
