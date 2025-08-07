package com.example.InfluenceurMarque.serviceImpl;
import com.example.InfluenceurMarque.dto.ContractDto;
import com.example.InfluenceurMarque.entity.Contract;
import com.example.InfluenceurMarque.repository.ContractRepository;
import com.example.InfluenceurMarque.repository.InfluencerRepository;
import com.example.InfluenceurMarque.repository.PartnerRepository;
import com.example.InfluenceurMarque.repository.ProjectRepository;
import com.example.InfluenceurMarque.service.ContractService;
import com.example.InfluenceurMarque.transformer.ContractTransformer;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Data
@NoArgsConstructor
public class ContractServiceImpl extends GenericServiceImpl<ContractDto, Contract> implements ContractService {
    @Autowired
    private ContractTransformer contractTransformer;

    @Autowired
    private ContractRepository contractRepository;
    @Autowired
    private InfluencerRepository influencerRepository;
    @Autowired
    private PartnerRepository partnerRepository;
    @Autowired
    private ProjectRepository projectRepository;
    @Override
    public ContractDto update(ContractDto newDTO, Long id) throws Exception {
        return contractTransformer.fromEntityToDto(contractRepository.findById(id)
                .map(contract-> {
                    contract.setTermsAndConditions(newDTO.getTermsAndConditions());
                    contract.setInfluencer(influencerRepository.findById(newDTO.getInfluencerId()).get());
                    contract.setProject(projectRepository.findById(newDTO.getProjectId()).get());
                    contract.setPartner(partnerRepository.findById(newDTO.getPartnerId()).get());
                    contract.setStatus(newDTO.getStatus());
                    return contractRepository.save(contract);
                })
                .orElseGet(() -> {
                    newDTO.setId(id);
                    return contractRepository.save(contractTransformer.fromDtoToEntity(newDTO));
                })
        );
    }

    @Override
    public List<ContractDto> getContractsByUserId(Long userId) throws Exception{
        List<ContractDto> contracts = contractTransformer.fromEntityListToDtoList(
                contractRepository.findByInfluencerIdOrProjectPartnerId(userId)
        );

        return contracts;
    }
}
