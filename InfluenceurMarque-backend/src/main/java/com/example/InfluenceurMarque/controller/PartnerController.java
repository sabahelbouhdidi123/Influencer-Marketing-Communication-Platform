package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.dto.PartnerDto;
import com.example.InfluenceurMarque.repository.UserProfileRepository;
import com.example.InfluenceurMarque.service.PartnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/partner")
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class PartnerController {
    @Autowired
    private PartnerService partnerService;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @GetMapping("/allPartners")
    public List<PartnerDto> allPartners() throws Exception {
        return partnerService.getAll();
    }

    @GetMapping("/showPartner/{id}")
    public PartnerDto getPartner(@PathVariable Long id) throws Exception {
        return partnerService.get(id);
    }

    @PostMapping("/addPartner")
    public ResponseEntity<Map<String, String>> save(@RequestBody PartnerDto partnerDto) throws Exception {
        if (userProfileRepository.findUserProfileByEmail(partnerDto.getEmail()) != null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "A user with this email already exists.");
            return ResponseEntity.badRequest().body(error);
        }

        partnerDto.setCreated_at(LocalDateTime.now());
        partnerService.add(partnerDto);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Influencer successfully added.");
        return ResponseEntity.ok(response);
    }


    @PostMapping("/addPartners")
    public void addPartnerList(@RequestBody List<PartnerDto> partnerDtoList) throws Exception {
        partnerService.addList(partnerDtoList);
    }

    @PutMapping("/updatePartner/{idPartner}")
    public PartnerDto updatePartner(@RequestBody PartnerDto newPartnerDTO, @PathVariable Long idPartner) throws Exception {
        return partnerService.update(newPartnerDTO,idPartner);
    }

    @DeleteMapping("/deletePartner/{idPartner}")
    public void deletePartner(@PathVariable Long idPartner) throws Exception {
        partnerService.delete(idPartner);
    }
}
