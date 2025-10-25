package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.controller;

import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.JobResponse;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.config.UserPrincipal;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping
    public ResponseEntity<?> getAllJobs() {
        try {
            List<JobResponse> jobs = jobService.getAllJobs();
            return ResponseEntity.ok(jobs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AuthController.ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/apply")
    @PreAuthorize("hasRole('APPLICANT')")
    public ResponseEntity<?> applyToJob(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestParam("job_id") Long jobId) {
        try {
            String message = jobService.applyToJob(jobId, userPrincipal.getId());
            return ResponseEntity.ok(new SuccessResponse(message));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthController.ErrorResponse(e.getMessage()));
        }
    }

    public static class SuccessResponse {
        private String message;

        public SuccessResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}