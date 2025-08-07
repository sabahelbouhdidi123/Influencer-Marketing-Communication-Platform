package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.dto.ContractDto;
import com.example.InfluenceurMarque.dto.ProjectDto;
import com.example.InfluenceurMarque.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/project")
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class ProjectController {
    @Autowired
    private ProjectService projectService;

    @GetMapping("/allProjects")
    public List<ProjectDto> allProjects() throws Exception {
        return projectService.getAll();
    }

    @GetMapping("/showProject/{id}")
    public ProjectDto getProject(@PathVariable Long id) throws Exception {
        return projectService.get(id);
    }

    @PostMapping("/addProject")
    public void save(@RequestBody ProjectDto projectDto) throws Exception {
        projectDto.setCreated_at(LocalDateTime.now());
        projectService.add(projectDto);
    }

    @PostMapping("/addProjects")
    public void addProjectList(@RequestBody List<ProjectDto> projectDtoList) throws Exception {
        for (ProjectDto dto :projectDtoList) {
            dto.setCreated_at(LocalDateTime.now());
        }
        projectService.addList(projectDtoList);
    }

    @PutMapping("/updateProject/{idProject}")
    public ProjectDto updateProject(@RequestBody ProjectDto newProjectDTO, @PathVariable Long idProject) throws Exception {
        return projectService.update(newProjectDTO,idProject);
    }

    @DeleteMapping("/deleteProject/{idProject}")
    public void deleteProject(@PathVariable Long idProject) throws Exception {
        projectService.delete(idProject);
    }

    @GetMapping("/partnerProject/{partnerId}")
    public ResponseEntity<List<ProjectDto>> getProjectsForPartner(@PathVariable Long partnerId) {
        List<ProjectDto> projects = projectService.getProjectsForUser(partnerId);
        return ResponseEntity.ok(projects);
    }
}
