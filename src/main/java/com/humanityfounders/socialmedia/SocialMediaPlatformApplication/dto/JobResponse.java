package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime postedOn;
    private Integer totalApplications;
    private String companyName;
    private String postedBy;
    private List<ApplicantSummary> applicants;
}