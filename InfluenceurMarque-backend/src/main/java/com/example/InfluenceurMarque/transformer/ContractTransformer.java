package com.example.InfluenceurMarque.transformer;

import com.example.InfluenceurMarque.dto.ContractDto;
import com.example.InfluenceurMarque.entity.Contract;
import com.example.InfluenceurMarque.repository.InfluencerRepository;
import com.example.InfluenceurMarque.repository.PartnerRepository;
import com.example.InfluenceurMarque.repository.ProjectRepository;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Component
public class ContractTransformer implements Transformer<ContractDto, Contract>{
    @Autowired
    private InfluencerRepository influencerRepository;
    @Autowired
    private PartnerRepository partnerRepository;
    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public ContractDto fromEntityToDto(Contract contract) {
        return ContractDto.builder()
                .id(contract.getIdContract())
                .termsAndConditions(contract.getTermsAndConditions())
                .influencerId(contract.getInfluencer().getId())
                .partnerId(contract.getPartner().getId())
                .projectId(contract.getProject().getIdProject())
                .status(contract.getStatus())
                .created_at(contract.getCreated_at())
                .build();
    }

    @Override
    public Contract fromDtoToEntity(ContractDto contractDto) {
        if (contractDto == null) {
            return null;
        }
        return Contract.builder()
                .idContract(contractDto.getId())
                .termsAndConditions(contractDto.getTermsAndConditions())
                .influencer(influencerRepository.findById(contractDto.getInfluencerId()).get())
                .partner(partnerRepository.findById(contractDto.getPartnerId()).get())
                .project(projectRepository.findById(contractDto.getProjectId()).get())
                .status(contractDto.getStatus())
                .created_at(contractDto.getCreated_at())
                .build();
    }

    @Override
    public List<ContractDto> fromEntityListToDtoList(List<Contract> contracts) {
        List<ContractDto> contractDTOList = new ArrayList<>();

        for (Contract contract : contracts) {
            contractDTOList.add(this.fromEntityToDto(contract));
        }

        return contractDTOList;
    }

    @Override
    public List<Contract> fromDtoListToEntityList(List<ContractDto> contractDtos) {
        if (contractDtos == null) {
            return null;
        }
        List<Contract> contractList = new ArrayList<>();

        for (ContractDto contractDto : contractDtos) {
            contractList.add(this.fromDtoToEntity(contractDto));
        }

        return contractList;
    }
}
