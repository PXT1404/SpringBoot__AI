package com.iot.spring_learning_demo.controller;

import com.iot.spring_learning_demo.service.ProfileService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProfileController {
    private final ProfileService profileService;


    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }
    @GetMapping("/profile")
    public void infomation(){
        profileService.information();
    }
}
