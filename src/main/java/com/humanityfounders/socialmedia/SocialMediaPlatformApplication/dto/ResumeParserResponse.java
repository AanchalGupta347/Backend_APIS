package com.humanityfounders.socialmedia.SocialMediaPlatformApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeParserResponse {
    private String name;
    private String email;
    private String phone;
    private List<String> skills;
    private List<Education> education;
    private List<Experience> experience;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Education {
        private String name;
        private String url;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Experience {
        private String name;
        private String url;
        private List<String> dates;
    }
}