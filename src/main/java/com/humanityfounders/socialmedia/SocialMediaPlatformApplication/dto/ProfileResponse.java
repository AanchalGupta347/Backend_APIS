package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String skills;
    private String education;
    private String experience;
    private String resumeFileAddress;
}