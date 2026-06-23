package com.mentorbridge.mentor.student.dto;

import com.mentorbridge.mentor.user.EducationLevel;
import lombok.Data;

import java.util.List;

@Data
public class UpdateStudentProfileRequest {
    private EducationLevel educationLevel;
    private List<String> interests;
}
