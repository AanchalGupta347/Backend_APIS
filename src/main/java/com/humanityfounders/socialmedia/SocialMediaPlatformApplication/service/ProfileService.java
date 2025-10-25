package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.service;

import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.ProfileResponse;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.ResumeParserResponse;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.model.Profile;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.model.User;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.repository.ProfileRepository;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FileStorageService fileStorageService;

    @Autowired
    private ResumeParserService resumeParserService;

    @Transactional
    public ProfileResponse uploadResume(Long userId, MultipartFile file) {
        if (!fileStorageService.isValidResumeFile(file)) {
            throw new RuntimeException("Invalid file format. Only PDF and DOCX are allowed");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getUserType() != User.UserType.APPLICANT) {
            throw new RuntimeException("Only applicants can upload resumes");
        }

        try {
            String fileName = fileStorageService.storeFile(file);

            ResumeParserResponse parserResponse = resumeParserService.parseResume(file);

            Profile profile = profileRepository.findByApplicantId(userId)
                    .orElse(new Profile());

            profile.setApplicant(user);
            profile.setResumeFileAddress(fileName);
            profile.setName(parserResponse.getName() != null ? parserResponse.getName() : user.getName());
            profile.setEmail(parserResponse.getEmail() != null ? parserResponse.getEmail() : user.getEmail());
            profile.setPhone(parserResponse.getPhone() != null ? parserResponse.getPhone() : "");
            profile.setSkills(resumeParserService.convertSkillsToString(parserResponse));
            profile.setEducation(resumeParserService.convertEducationToString(parserResponse));
            profile.setExperience(resumeParserService.convertExperienceToString(parserResponse));

            Profile savedProfile = profileRepository.save(profile);

            return convertToProfileResponse(savedProfile);

        } catch (Exception e) {
            throw new RuntimeException("Failed to upload and parse resume: " + e.getMessage());
        }
    }

    public ProfileResponse getApplicantProfile(Long applicantId) {
        Profile profile = profileRepository.findByApplicantId(applicantId)
                .orElseThrow(() -> new RuntimeException("Profile not found for applicant"));

        return convertToProfileResponse(profile);
    }

    private ProfileResponse convertToProfileResponse(Profile profile) {
        return new ProfileResponse(
                profile.getId(),
                profile.getName(),
                profile.getEmail(),
                profile.getPhone(),
                profile.getSkills(),
                profile.getEducation(),
                profile.getExperience(),
                profile.getResumeFileAddress()
        );
    }
}