package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto.ResumeParserResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.stream.Collectors;

@Service
public class ResumeParserService {

    @Value("${resume.parser.api.url}")
    private String apiUrl;

    @Value("${resume.parser.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public ResumeParserService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public ResumeParserResponse parseResume(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File cannot be null or empty");
        }

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.set("apikey", apiKey);

        // Prepare request
        HttpEntity<byte[]> requestEntity = new HttpEntity<>(file.getBytes(), headers);

        // Call API
        ResponseEntity<String> response = restTemplate.exchange(
                apiUrl,
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        if (response.getStatusCode() != HttpStatus.OK) {
            throw new RuntimeException("Failed to parse resume. Status: " + response.getStatusCode() +
                    ", Body: " + response.getBody());
        }

        // Convert JSON to Object
        return objectMapper.readValue(response.getBody(), ResumeParserResponse.class);
    }

    public String convertSkillsToString(ResumeParserResponse response) {
        if (response == null || response.getSkills() == null || response.getSkills().isEmpty()) {
            return "";
        }
        return String.join(", ", response.getSkills());
    }

    public String convertEducationToString(ResumeParserResponse response) {
        if (response == null || response.getEducation() == null || response.getEducation().isEmpty()) {
            return "";
        }

        return response.getEducation().stream()
                .map(ResumeParserResponse.Education::getName)
                .filter(name -> name != null && !name.isEmpty())
                .collect(Collectors.joining("; "));
    }

    public String convertExperienceToString(ResumeParserResponse response) {
        if (response == null || response.getExperience() == null || response.getExperience().isEmpty()) {
            return "";
        }

        return response.getExperience().stream()
                .map(exp -> {
                    StringBuilder sb = new StringBuilder(exp.getName());
                    if (exp.getDates() != null && !exp.getDates().isEmpty()) {
                        sb.append(" (").append(String.join(" - ", exp.getDates())).append(")");
                    }
                    return sb.toString();
                })
                .collect(Collectors.joining("; "));
    }
}
