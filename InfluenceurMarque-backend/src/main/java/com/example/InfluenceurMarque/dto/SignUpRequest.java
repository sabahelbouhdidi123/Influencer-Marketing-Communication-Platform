package com.example.InfluenceurMarque.dto;

import com.example.InfluenceurMarque.entity.UserProfile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequest {
    private String name;
    private String email;
    private UserProfile.UserType userType;
    private String profileImage;
}
