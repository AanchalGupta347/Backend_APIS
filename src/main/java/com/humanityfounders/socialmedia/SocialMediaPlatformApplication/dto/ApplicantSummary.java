package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantSummary {
    private Long id;
    private String name;
    private String email;
    private String profileHeadline;
}
