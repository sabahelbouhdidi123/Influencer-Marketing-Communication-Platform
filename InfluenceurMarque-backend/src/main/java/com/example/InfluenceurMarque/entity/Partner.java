package com.example.InfluenceurMarque.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Partner extends UserProfile{
    @OneToMany(mappedBy = "partner")
    private List<Project> projects;

    @OneToMany(mappedBy = "partner")
    private List<Contract> contracts;
}
