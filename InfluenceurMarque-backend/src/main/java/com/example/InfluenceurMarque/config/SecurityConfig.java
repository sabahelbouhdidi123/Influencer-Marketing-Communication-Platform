package com.example.InfluenceurMarque.config;

import com.example.InfluenceurMarque.jwtService.JwtServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import static com.example.InfluenceurMarque.enums.Permission.*;
import static com.example.InfluenceurMarque.enums.Role.*;
import static org.springframework.http.HttpMethod.*;

@EnableWebSecurity
@RequiredArgsConstructor
@Configuration
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final JwtServiceImpl jwtService;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

        httpSecurity
                .cors(Customizer.withDefaults())
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/register","/validateRegistrationToken","/authenticate", "/influencer/addInfluencer", "/partner/addPartner").permitAll()
                        .requestMatchers(
                                "/contract/allContracts",
                                "/influencer/addInfluencers",
                                "/influencer/deleteInfluencer/*",
                                "/message/allMessages",
                                "/partner/allPartners",
                                "/partner/addPartners",
                                "/partner/deletePartner/*",
                                "/project/allProjects",
                                "/deleteSocialMedia/*"
                        ).hasRole(ADMIN.name())
                        .requestMatchers(
                                "/influencer/updateInfluencer/*",
                                "/message/addMessage",
                                "/message/addMessages",
                                "/message/updateMessage/*",
                                "/message/deleteMessage/*",
                                "/contract/updateContract/*"
                                ).hasAnyRole(INFLUENCER.name(), PARTNER.name())
                        .requestMatchers(
                                "/partnerProject/*",
                                "/contract/addContract",
                                "/contract/addContracts",
                                "/contract/deleteContract/*",
                                "/partner/updatePartner/*",
                                "/project/addProject",
                                "/project/addProjects",
                                "/project/updateProject/*",
                                "/project/deleteProject/*",
                                "/userMessages/*"
                        ).hasRole(PARTNER.name())
                        .requestMatchers(
                                "/showCurrentUser",
                                "/contract/showContract",
                                "/influencer/showInfluencer",
                                "/message/showMessage",
                                "/partner/showPartner",
                                "/socialMedia/allSocialMedias",
                                "/socialMedia/showSocialMedia",
                                "/showUserProfile/*",
                                "/contract/userContract/*",
                                "/project/showProject",
                                "/influencer/allInfluencers"
                        ).hasAnyRole(INFLUENCER.name(), PARTNER.name(), ADMIN.name())
                        .requestMatchers("/socialMedia/socialMedia/*").hasRole(INFLUENCER.name())
                        .anyRequest().authenticated()
                )
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)

        ;
        return httpSecurity.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        final DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService());
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
       return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public UserDetailsService userDetailsService(){
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
                    return jwtService.findUserByEmail(email);
            }
        };
    }

}
