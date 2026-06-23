package com.mentorbridge.mentor.admin.dto;

import com.mentorbridge.mentor.user.MentorStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class PendingMentorResponse {
    private UUID id;
    private String name;
    private String email;
    private String jobTitle;
    private String company;
    private Integer experienceYears;
    private String field;
    private MentorStatus status;
    private LocalDateTime createdAt;
}
