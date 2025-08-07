package com.example.InfluenceurMarque.serviceImpl;
import com.example.InfluenceurMarque.dto.ProjectDto;
import com.example.InfluenceurMarque.entity.Project;
import com.example.InfluenceurMarque.repository.ProjectRepository;
import com.example.InfluenceurMarque.service.ProjectService;
import com.example.InfluenceurMarque.transformer.ContractTransformer;
import com.example.InfluenceurMarque.transformer.PartnerTransformer;
import com.example.InfluenceurMarque.transformer.ProjectTransformer;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Data
@NoArgsConstructor
public class ProjectServiceImpl extends GenericServiceImpl<ProjectDto, Project> implements ProjectService {
    @Autowired
    private ProjectTransformer projectTransformer;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private ContractTransformer contractTransformer;
    @Autowired
    private PartnerTransformer partnerTransformer;
    @Override
    public ProjectDto update(ProjectDto newDTO, Long id) throws Exception {
        return projectTransformer.fromEntityToDto(projectRepository.findById(id)
                .map(project-> {
                    project.setName(newDTO.getName());
                    project.setDescription(newDTO.getDescription());
                    project.setContracts(contractTransformer.fromDtoListToEntityList(newDTO.getContractsDto()));
                    project.setPartner(partnerTransformer.fromDtoToEntity(newDTO.getPartnerDto()));
                    return projectRepository.save(project);
                })
                .orElseGet(() -> {
                    newDTO.setId(id);
                    return projectRepository.save(projectTransformer.fromDtoToEntity(newDTO));
                })
        );
    }

    @Override
    public List<ProjectDto> getProjectsForUser(Long partnerId) {
        return projectTransformer.fromEntityListToDtoList(projectRepository.findByPartnerId(partnerId));
    }
}
