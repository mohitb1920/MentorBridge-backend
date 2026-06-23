package com.mentorbridge.mentor.service;

import com.mentorbridge.mentor.dto.StudentRegisterRequest;
import com.mentorbridge.mentor.dto.StudentResponse;

public interface StudentService {
    StudentResponse register(StudentRegisterRequest request);
}

