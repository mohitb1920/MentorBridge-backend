package com.mentorbridge.mentor.mentor.dto;

import com.mentorbridge.mentor.user.MentorStatus;
import com.mentorbridge.mentor.user.TimelineType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class MentorProfileRequest {

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    @NotBlank(message = "Company is required")
    private String company;

    @NotNull(message = "Experience years is required")
    private Integer experienceYears;

    private String field;
    private String college;
    private String degree;
    private String linkedin;
    private String careerStory;
    private String whyMentor;
    private String bio;
    private String imageUrl;
    private List<String> specialties;
    private List<String> skills;
    private List<String> industries;
    private List<TimelineEntry> timeline;
    private List<AvailabilityEntry> availability;

    @Data
    public static class TimelineEntry {
        private String year;
        private String title;
        private String org;
        private TimelineType type;
        private Integer sortOrder;
    }

    @Data
    public static class AvailabilityEntry {
        private String day;
        private Integer slots;
    }
}
