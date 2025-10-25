package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.service;

import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.ApplicantSummary;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.JobRequest;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.JobResponse;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.model.Job;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.model.User;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.repository.JobRepository;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public JobResponse createJob(Long adminId, JobRequest jobRequest) {
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        if (admin.getUserType() != User.UserType.ADMIN) {
            throw new RuntimeException("Only admins can create jobs");
        }

        Job job = new Job();
        job.setTitle(jobRequest.getTitle());
        job.setDescription(jobRequest.getDescription());
        job.setCompanyName(jobRequest.getCompanyName());
        job.setPostedOn(LocalDateTime.now());
        job.setTotalApplications(0);
        job.setPostedBy(admin);

        Job savedJob = jobRepository.save(job);

        return convertToJobResponse(savedJob);
    }

    public JobResponse getJobById(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        return convertToJobResponse(job);
    }

    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(this::convertToJobResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public String applyToJob(Long jobId, Long applicantId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        User applicant = userRepository.findById(applicantId)
                .orElseThrow(() -> new RuntimeException("Applicant not found"));

        if (applicant.getUserType() != User.UserType.APPLICANT) {
            throw new RuntimeException("Only applicants can apply to jobs");
        }

        if (job.getApplicants().contains(applicant)) {
            throw new RuntimeException("Already applied to this job");
        }

        job.getApplicants().add(applicant);
        job.setTotalApplications(job.getTotalApplications() + 1);
        jobRepository.save(job);

        return "Successfully applied to job";
    }

    public List<ApplicantSummary> getAllApplicants() {
        List<User> applicants = userRepository.findByUserType(User.UserType.APPLICANT);
        return applicants.stream()
                .map(this::convertToApplicantSummary)
                .collect(Collectors.toList());
    }

    private JobResponse convertToJobResponse(Job job) {
        List<ApplicantSummary> applicantSummaries = job.getApplicants().stream()
                .map(this::convertToApplicantSummary)
                .collect(Collectors.toList());

        return new JobResponse(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getPostedOn(),
                job.getTotalApplications(),
                job.getCompanyName(),
                job.getPostedBy().getName(),
                applicantSummaries
        );
    }

    private ApplicantSummary convertToApplicantSummary(User user) {
        return new ApplicantSummary(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getProfileHeadline()
        );
    }
}
