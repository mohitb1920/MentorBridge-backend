package com.mentorbridge.mentor.mentor.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class MentorListItemResponse {
    private UUID id;
    private String name;
    private String jobTitle;
    private String company;
    private Integer experienceYears;
    private String field;
    private String college;
    private boolean verified;
    private String imageUrl;
    private List<String> specialties;
    private BigDecimal rating;
}
