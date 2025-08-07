package com.example.InfluenceurMarque.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PartnerDto extends UserProfileDto {
    private List<ProjectDto> projectsDto;
}
