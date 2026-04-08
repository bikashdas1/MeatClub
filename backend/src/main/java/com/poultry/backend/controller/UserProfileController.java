package com.poultry.backend.controller;

import com.poultry.backend.entity.UserProfile;
import com.poultry.backend.service.UserProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/profile")
public class UserProfileController {

    private final UserProfileService service;

    public UserProfileController(UserProfileService service) {
        this.service = service;
    }

    @PostMapping("/{userId}")
    public UserProfile createOrUpdate(@PathVariable UUID userId,
                                      @RequestBody UserProfile profile) {
        return service.createOrUpdateProfile(userId, profile);
    }

    @GetMapping("/{userId}")
    public UserProfile getProfile(@PathVariable UUID userId) {
        return service.getProfile(userId);
    }
}