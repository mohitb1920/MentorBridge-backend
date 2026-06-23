package com.mentorbridge.mentor.service.impl;

import com.mentorbridge.mentor.dto.StudentRegisterRequest;
import com.mentorbridge.mentor.dto.StudentResponse;
import com.mentorbridge.mentor.entity.Student;
import com.mentorbridge.mentor.repository.StudentRepository;
import com.mentorbridge.mentor.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public StudentResponse register(StudentRegisterRequest request) {
        // Check if email already exists
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        // Create student entity
        Student student = Student.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .grade(request.getGrade())
                .isVerified(true)
                .build();

        // Save student
        Student savedStudent = studentRepository.save(student);

        // Build and return response
        return StudentResponse.builder()
                .id(savedStudent.getId())
                .fullName(savedStudent.getFullName())
                .email(savedStudent.getEmail())
                .grade(savedStudent.getGrade())
                .createdAt(savedStudent.getCreatedAt())
                .build();
    }
}

