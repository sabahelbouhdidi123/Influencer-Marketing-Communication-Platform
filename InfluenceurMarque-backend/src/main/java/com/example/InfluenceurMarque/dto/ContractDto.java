package com.example.InfluenceurMarque.dto;

import com.example.InfluenceurMarque.entity.Contract;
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
public class ContractDto {
    private Long id;
    private Long projectId;
    private Long influencerId;
    private Long partnerId;
    private String termsAndConditions;
    private Contract.ContractStatus status;
    private LocalDateTime created_at;
}
