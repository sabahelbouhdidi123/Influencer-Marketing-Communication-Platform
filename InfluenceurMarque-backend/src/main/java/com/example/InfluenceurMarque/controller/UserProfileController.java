package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.dto.UserProfileDto;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/userProfile")
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class UserProfileController {
    @Autowired
    private UserProfileService userProfileService;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @GetMapping("/allUserProfiles")
    public List<UserProfileDto> allUserProfiles() throws Exception {
        return userProfileService.getAll();
    }

    @GetMapping("/showUserProfile/{id}")
    public UserProfileDto getUserProfile(@PathVariable Long id) throws Exception {
        return userProfileService.get(id);
    }

    @PostMapping("/addUserProfile")
    public ResponseEntity<Map<String, String>> save(@RequestBody UserProfileDto userProfileDto) throws Exception {
        if (userProfileRepository.findUserProfileByEmail(userProfileDto.getEmail()) != null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "A user with this email already exists.");
            return ResponseEntity.badRequest().body(error);
        }

        userProfileDto.setCreated_at(LocalDateTime.now());
        userProfileService.add(userProfileDto);

        Map<String, String> response = new HashMap<>();
        response.put("message", "UserProfile successfully added.");
        return ResponseEntity.ok(response);
    }



    @PostMapping("/addUserProfiles")
    public void addUserProfileList(@RequestBody List<UserProfileDto> userProfileDTOList) throws Exception {
        for (UserProfileDto dto : userProfileDTOList) {
            dto.setCreated_at(LocalDateTime.now());
        }
        userProfileService.addList(userProfileDTOList);
    }

    @PutMapping("/updateUserProfile/{idUserProfile}")
    public UserProfileDto updateUserProfile(@RequestBody UserProfileDto newUserProfileDTO, @PathVariable Long idUserProfile) throws Exception {
        return userProfileService.update(newUserProfileDTO,idUserProfile);
    }

    @DeleteMapping("/deleteUserProfile/{idUserProfile}")
    public void deleteUserProfile(@PathVariable Long idUserProfile) throws Exception {
        userProfileService.delete(idUserProfile);
    }
}
