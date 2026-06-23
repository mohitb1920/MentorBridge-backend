package com.mentorbridge.mentor.student.dto;

import com.mentorbridge.mentor.user.EducationLevel;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class StudentProfileResponse {
    private EducationLevel educationLevel;
    private List<String> interests;
}
