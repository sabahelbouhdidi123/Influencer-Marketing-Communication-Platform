package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.dto.SocialMediaDto;
import com.example.InfluenceurMarque.service.SocialMediaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/socialMedia")
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class SocialMediaController {
    @Autowired
    private SocialMediaService socialMediaService;

    @GetMapping("/allSocialMedias")
    public List<SocialMediaDto> allSocialMedias() throws Exception {
        return socialMediaService.getAll();
    }

    @GetMapping("/showSocialMedia/{id}")
    public SocialMediaDto getSocialMedia(@PathVariable Long id) throws Exception {
        return socialMediaService.get(id);
    }

    @PostMapping("/addSocialMedia")
    public void save(@RequestBody SocialMediaDto socialMediaDto) throws Exception {
        socialMediaService.add(socialMediaDto);
    }

    @PostMapping("/addSocialMedias")
    public void addSocialMediaList(@RequestBody List<SocialMediaDto> socialMediaDtoList) throws Exception {
        socialMediaService.addList(socialMediaDtoList);
    }

    @PutMapping("/updateSocialMedia/{idSocialMedia}")
    public SocialMediaDto updateSocialMedia(@RequestBody SocialMediaDto newSocialMediaDTO, @PathVariable Long idSocialMedia) throws Exception {
        return socialMediaService.update(newSocialMediaDTO,idSocialMedia);
    }

    @DeleteMapping("/deleteSocialMedia/{idSocialMedia}")
    public void deleteSocialMedia(@PathVariable Long idSocialMedia) throws Exception {
        socialMediaService.delete(idSocialMedia);
    }
}
