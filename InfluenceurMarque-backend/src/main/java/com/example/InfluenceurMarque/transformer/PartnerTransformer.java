package com.example.InfluenceurMarque.transformer;

import com.example.InfluenceurMarque.dto.PartnerDto;
import com.example.InfluenceurMarque.entity.Partner;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Component
public class PartnerTransformer implements Transformer<PartnerDto, Partner>{
    @Autowired
    private MessageTransformer messageTransformer;

    @Autowired
    private ContractTransformer contractTransformer;
    @Override
    public PartnerDto fromEntityToDto(Partner partner) {
        return PartnerDto.builder()
                .id(partner.getId())
                .name(partner.getName())
                .email(partner.getEmail())
                .description(partner.getDescription())
                .password(partner.getPassword())
                .profilePicture(partner.getProfilePicture())
                .userType(partner.getUserType())
                .country(partner.getCountry())
                .city(partner.getCity())
                .created_at(partner.getCreated_at())
                .sentMessagesDto(messageTransformer.fromEntityListToDtoList(partner.getSentMessages()))
                .ReceivedMessagesDto(messageTransformer.fromEntityListToDtoList(partner.getReceivedMessages()))
                .contractsDto(contractTransformer.fromEntityListToDtoList(partner.getContracts()))
                .build();
    }

    @Override
    public Partner fromDtoToEntity(PartnerDto partnerDto) {
        return Partner.builder()
                .id(partnerDto.getId())
                .name(partnerDto.getName())
                .email(partnerDto.getEmail())
                .description(partnerDto.getDescription())
                .password(partnerDto.getPassword())
                .profilePicture(partnerDto.getProfilePicture())
                .userType(partnerDto.getUserType())
                .country(partnerDto.getCountry())
                .city(partnerDto.getCity())
                .created_at(partnerDto.getCreated_at())
                .sentMessages(messageTransformer.fromDtoListToEntityList(partnerDto.getSentMessagesDto()))
                .ReceivedMessages(messageTransformer.fromDtoListToEntityList(partnerDto.getReceivedMessagesDto()))
                .contracts(contractTransformer.fromDtoListToEntityList(partnerDto.getContractsDto()))
                .build();
    }

    @Override
    public List<PartnerDto> fromEntityListToDtoList(List<Partner> partners) {
        List<PartnerDto> partnerDTOList = new ArrayList<>();

        for (Partner partner : partners) {
            partnerDTOList.add(this.fromEntityToDto(partner));
        }

        return partnerDTOList;
    }

    @Override
    public List<Partner> fromDtoListToEntityList(List<PartnerDto> partnerDtos) {
        List<Partner> partnerList = new ArrayList<>();

        for (PartnerDto partnerDto : partnerDtos) {
            partnerList.add(this.fromDtoToEntity(partnerDto));
        }

        return partnerList;
    }
}
