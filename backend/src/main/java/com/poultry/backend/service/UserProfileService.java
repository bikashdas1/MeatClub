package com.poultry.backend.service;

import com.poultry.backend.entity.User;
import com.poultry.backend.entity.UserProfile;
import com.poultry.backend.repository.UserProfileRepository;
import com.poultry.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserProfileService {

    private final UserProfileRepository profileRepo;
    private final UserRepository userRepo;

    public UserProfileService(UserProfileRepository profileRepo, UserRepository userRepo) {
        this.profileRepo = profileRepo;
        this.userRepo = userRepo;
    }

    public UserProfile createOrUpdateProfile(UUID userId, UserProfile profile) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        profile.setUser(user);
        return profileRepo.save(profile);
    }

    public UserProfile getProfile(UUID userId) {
        return profileRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }
}