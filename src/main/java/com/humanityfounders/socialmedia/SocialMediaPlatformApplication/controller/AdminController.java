package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.controller;


import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.ApplicantSummary;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.JobRequest;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.JobResponse;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.ProfileResponse;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.config.UserPrincipal;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.service.JobService;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private JobService jobService;

    @Autowired
    private ProfileService profileService;

    @PostMapping("/job")
    public ResponseEntity<?> createJob(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @Valid @RequestBody JobRequest jobRequest) {
        try {
            JobResponse response = jobService.createJob(userPrincipal.getId(), jobRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthController.ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/job/{job_id}")
    public ResponseEntity<?> getJob(@PathVariable("job_id") Long jobId) {
        try {
            JobResponse response = jobService.getJobById(jobId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new AuthController.ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/applicants")
    public ResponseEntity<?> getAllApplicants() {
        try {
            List<ApplicantSummary> applicants = jobService.getAllApplicants();
            return ResponseEntity.ok(applicants);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AuthController.ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/applicant/{applicant_id}")
    public ResponseEntity<?> getApplicantProfile(@PathVariable("applicant_id") Long applicantId) {
        try {
            ProfileResponse response = profileService.getApplicantProfile(applicantId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new AuthController.ErrorResponse(e.getMessage()));
        }
    }
}