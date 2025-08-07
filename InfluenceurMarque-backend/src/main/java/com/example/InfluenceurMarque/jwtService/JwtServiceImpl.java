package com.example.InfluenceurMarque.jwtService;

import com.example.InfluenceurMarque.entity.UserProfile;
import com.example.InfluenceurMarque.enums.Role;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.util.Collection;

import static com.example.InfluenceurMarque.enums.Role.*;

@Service
@Data
@AllArgsConstructor
public class JwtServiceImpl implements JwtService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Override
    public UserDetails findUserByEmail(String email){

        UserProfile userProfile=userProfileRepository.findUserProfileByEmail(email);

        String password;
        String userName;
        Role role;

        if(userProfile!=null){
            password=userProfile.getPassword();
            userName= userProfile.getEmail();
            if(userProfile.getUserType() == UserProfile.UserType.ADMIN) {
                role = ADMIN;
            } else if(userProfile.getUserType() == UserProfile.UserType.PARTNER) {
                role = PARTNER;
            } else if(userProfile.getUserType() == UserProfile.UserType.INFLUENCER) {
                role = INFLUENCER;
            } else {
                throw new RuntimeException("No Role assigned to this User");
            }


        } else {
            throw new RuntimeException("User Not Found");
        }

        UserDetails userDetails = new UserDetails() {


            @Override
            public Collection<? extends GrantedAuthority> getAuthorities() {
                return role.getAuthorities();
            }

            @Override
            public String getPassword() {
                return password;
            }

            @Override
            public String getUsername() {
                return userName;
            }

            @Override
            public boolean isAccountNonExpired() {
                return true;
            }

            @Override
            public boolean isAccountNonLocked() {
                return true;
            }

            @Override
            public boolean isCredentialsNonExpired() {
                return true;
            }

            @Override
            public boolean isEnabled() {
                return true;
            }

        };

        return userDetails;
    }



}

