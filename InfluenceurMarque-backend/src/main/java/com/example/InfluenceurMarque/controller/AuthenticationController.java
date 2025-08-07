package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.config.JwtUtils;
import com.example.InfluenceurMarque.dto.AuthenticationDto;
import com.example.InfluenceurMarque.dto.SignUpRequest;
import com.example.InfluenceurMarque.dto.UserProfileDto;
import com.example.InfluenceurMarque.entity.UserProfile;
import com.example.InfluenceurMarque.jwtService.JwtServiceImpl;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.EmailService;
import com.example.InfluenceurMarque.service.UserProfileService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class AuthenticationController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final JwtServiceImpl jwtService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtils jwtUtil;

    @Autowired
    private UserProfileService userProfileService;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticate(@RequestBody AuthenticationDto request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getMail(), request.getPassword())
            );
            final UserDetails user = jwtService.findUserByEmail(request.getMail());

            if (user != null) {
                final String token = jwtUtils.generateToken(user);
                return ResponseEntity.ok(token);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
            }
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Authentication failed");
        }
    }

    @GetMapping("/showCurrentUser")
    public UserProfileDto getCurrentUser(String mail) throws Exception {
        return userProfileService.getCurrentUserProfile(mail);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody SignUpRequest request) throws Exception {
        if (userProfileRepository.findUserProfileByEmail(request.getEmail()) != null) {
            return ResponseEntity
                    .badRequest()
                    .body(Collections.singletonMap("error", "❌ A user with this email already exists."));
        }
        String token = jwtUtil.generateRegistrationToken(request.getEmail(),request.getName()
                ,request.getUserType().toString(),request.getProfileImage(),15);

        String link = "http://localhost:4200/complete-registration?token=" + token;

        emailService.sendRegistrationEmail(request.getEmail(), link);

        return ResponseEntity.ok(Collections.singletonMap("message", "✅ A confirmation email has been sent to your address. \n Please check your inbox."));

    }

    @PostMapping("/validateRegistrationToken")
    public ResponseEntity<?> validateToken(@RequestBody Map<String, String> body) {
        String token = body.get("token");

        try {
            Claims claims = jwtUtil.validateRegistrationToken(token);
            return ResponseEntity.ok(claims);
        } catch (ExpiredJwtException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token expiré");
        } catch (JwtException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Token invalide");
        }
    }

}
