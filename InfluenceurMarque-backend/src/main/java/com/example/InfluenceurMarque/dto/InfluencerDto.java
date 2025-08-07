package com.example.InfluenceurMarque.dto;

import com.example.InfluenceurMarque.entity.Contract;
import com.example.InfluenceurMarque.entity.SocialMedia;
import com.example.InfluenceurMarque.entity.UserProfile;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InfluencerDto extends UserProfileDto {

    private List<SocialMediaDto> socialMediaDto;
}
