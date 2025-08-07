package com.example.InfluenceurMarque.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;


@Entity
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Contract {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idContract;

    @ManyToOne
    @JoinColumn(name="idProject")
    private Project project;

    @ManyToOne
    @JoinColumn(name="idInfluencer")
    private Influencer influencer;

    @ManyToOne
    @JoinColumn(name="idPartner")
    private Partner partner;

    private String termsAndConditions;

    @Enumerated(EnumType.STRING)
    private ContractStatus status;

    private LocalDateTime created_at;

    public enum ContractStatus {
        IN_PROGRESS,
        SIGNED,
        REJECTED
    }

}
