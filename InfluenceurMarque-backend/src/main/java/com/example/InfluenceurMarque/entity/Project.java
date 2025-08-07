package com.example.InfluenceurMarque.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idProject;

    private String name;
    private String description;

    private LocalDateTime created_at;

    @ManyToOne
    @JoinColumn(name="id")
    private Partner partner;

    @OneToMany(mappedBy = "project")
    private List<Contract> contracts;
}
