package com.mentorbridge.mentor.dto;

import com.mentorbridge.mentor.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponse {

    private UUID id;
    private String fullName;
    private String email;
    private Student.Grade grade;
    private LocalDateTime createdAt;
}

