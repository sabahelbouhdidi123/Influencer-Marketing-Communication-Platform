package com.example.InfluenceurMarque.jwtService;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService{
    UserDetails findUserByEmail(String email);
}
