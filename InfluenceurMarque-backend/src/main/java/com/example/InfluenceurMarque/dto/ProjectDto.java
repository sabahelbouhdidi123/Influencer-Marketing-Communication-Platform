package com.example.InfluenceurMarque.dto;

import com.example.InfluenceurMarque.entity.Contract;
import com.example.InfluenceurMarque.entity.Partner;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDto {
    private Long id;

    private String name;
    private String description;

    private PartnerDto partnerDto;
    private List<ContractDto> contractsDto;
    private LocalDateTime created_at;
}
