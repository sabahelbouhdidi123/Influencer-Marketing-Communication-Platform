package com.example.InfluenceurMarque.dto;

import com.example.InfluenceurMarque.entity.Influencer;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialMediaDto {

    private Long id;
    private String platform;
    private String link;
    private Long influencerId;
}
