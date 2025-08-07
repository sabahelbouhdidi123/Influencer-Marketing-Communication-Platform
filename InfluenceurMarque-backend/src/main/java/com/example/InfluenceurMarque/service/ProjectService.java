package com.example.InfluenceurMarque.service;

import com.example.InfluenceurMarque.dto.ProjectDto;

import java.util.List;

public interface ProjectService extends GenericService<ProjectDto> {
    ProjectDto update(ProjectDto newDTO, Long id) throws Exception;
    List<ProjectDto> getProjectsForUser(Long partnerId);
}
