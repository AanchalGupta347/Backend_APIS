package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.controller;

import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.ProfileResponse;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.config.UserPrincipal;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping("/uploadResume")
    @PreAuthorize("hasRole('APPLICANT')")
    public ResponseEntity<?> uploadResume(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestParam("file") MultipartFile file) {
        try {
            ProfileResponse response = profileService.uploadResume(userPrincipal.getId(), file);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthController.ErrorResponse(e.getMessage()));
        }
    }
}
