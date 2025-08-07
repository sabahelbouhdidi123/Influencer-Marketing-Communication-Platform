package com.example.InfluenceurMarque.transformer;

import com.example.InfluenceurMarque.dto.ProjectDto;
import com.example.InfluenceurMarque.entity.Project;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Component
public class ProjectTransformer implements Transformer<ProjectDto, Project>{
    @Autowired
    private PartnerTransformer partnerTransformer;
    @Autowired
    private ContractTransformer contractTransformer;
    @Override
    public ProjectDto fromEntityToDto(Project project) {
        return ProjectDto.builder()
                .id(project.getIdProject())
                .name(project.getName())
                .description(project.getDescription())
                .partnerDto(partnerTransformer.fromEntityToDto(project.getPartner()))
                .contractsDto(contractTransformer.fromEntityListToDtoList(project.getContracts()))
                .created_at(project.getCreated_at())
                .build();
    }

    @Override
    public Project fromDtoToEntity(ProjectDto projectDto) {
        return Project.builder()
                .idProject(projectDto.getId())
                .name(projectDto.getName())
                .description(projectDto.getDescription())
                .partner(partnerTransformer.fromDtoToEntity(projectDto.getPartnerDto()))
                .contracts(contractTransformer.fromDtoListToEntityList(projectDto.getContractsDto()))
                .created_at(projectDto.getCreated_at())
                .build();
    }

    @Override
    public List<ProjectDto> fromEntityListToDtoList(List<Project> projects) {
        List<ProjectDto> projectDtoList = new ArrayList<>();

        for (Project project : projects) {
            projectDtoList.add(this.fromEntityToDto(project));
        }

        return projectDtoList;
    }

    @Override
    public List<Project> fromDtoListToEntityList(List<ProjectDto> projectDtos) {
        List<Project> projectList = new ArrayList<>();

        for (ProjectDto projectDto : projectDtos) {
            projectList.add(this.fromDtoToEntity(projectDto));
        }

        return projectList;
    }
}
