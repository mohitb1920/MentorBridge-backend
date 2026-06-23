package com.mentorbridge.mentor.mentor.dto;

import com.mentorbridge.mentor.user.MentorStatus;
import com.mentorbridge.mentor.user.TimelineType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class MentorDetailResponse {
    private UUID id;
    private String name;
    private String jobTitle;
    private String company;
    private Integer experienceYears;
    private String field;
    private String college;
    private String degree;
    private String linkedin;
    private String careerStory;
    private String whyMentor;
    private String bio;
    private String imageUrl;
    private boolean verified;
    private MentorStatus status;
    private BigDecimal rating;
    private Integer sessionsCompleted;
    private List<String> specialties;
    private List<String> skills;
    private List<String> industries;
    private List<TimelineItem> timeline;
    private List<AvailabilityItem> availability;

    @Data
    @Builder
    public static class TimelineItem {
        private String year;
        private String title;
        private String org;
        private TimelineType type;
    }

    @Data
    @Builder
    public static class AvailabilityItem {
        private String day;
        private int slots;
    }
}
