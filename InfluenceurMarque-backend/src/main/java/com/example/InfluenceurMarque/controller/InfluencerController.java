package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.dto.InfluencerDto;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.InfluencerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/influencer")
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class InfluencerController {
    @Autowired
    private InfluencerService influencerService;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @GetMapping("/allInfluencers")
    public List<InfluencerDto> allInfluencers() throws Exception {
        return influencerService.getAll();
    }

    @GetMapping("/showInfluencer/{id}")
    public InfluencerDto getInfluencer(@PathVariable Long id) throws Exception {
        return influencerService.get(id);
    }

    @PostMapping("/addInfluencer")
    public ResponseEntity<Map<String, String>> save(@RequestBody InfluencerDto influencerDto) throws Exception {
        if (userProfileRepository.findUserProfileByEmail(influencerDto.getEmail()) != null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "A user with this email already exists.");
            return ResponseEntity.badRequest().body(error);
        }

        influencerDto.setCreated_at(LocalDateTime.now());
        influencerService.add(influencerDto);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Influencer successfully added.");
        return ResponseEntity.ok(response);
    }



    @PostMapping("/addInfluencers")
    public void addInfluencerList(@RequestBody List<InfluencerDto> influencerDTOList) throws Exception {
        for (InfluencerDto dto : influencerDTOList) {
            dto.setCreated_at(LocalDateTime.now());
        }
        influencerService.addList(influencerDTOList);
    }

    @PutMapping("/updateInfluencer/{idInfluencer}")
    public InfluencerDto updateInfluencer(@RequestBody InfluencerDto newInfluencerDTO, @PathVariable Long idInfluencer) throws Exception {
        return influencerService.update(newInfluencerDTO,idInfluencer);
    }

    @DeleteMapping("/deleteInfluencer/{idInfluencer}")
    public void deleteInfluencer(@PathVariable Long idInfluencer) throws Exception {
        influencerService.delete(idInfluencer);
    }
}
