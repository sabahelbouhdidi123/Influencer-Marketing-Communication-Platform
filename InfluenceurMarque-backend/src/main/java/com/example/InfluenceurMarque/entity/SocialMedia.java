package com.example.InfluenceurMarque.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class SocialMedia {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idSocialMedia;

    private String platform;
    private String link;

    @ManyToOne
    @JoinColumn(name="idInfluencer")
    private Influencer influencer;
}
