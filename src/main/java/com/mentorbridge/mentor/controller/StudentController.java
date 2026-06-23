package com.mentorbridge.mentor.controller;

import com.mentorbridge.mentor.dto.StudentRegisterRequest;
import com.mentorbridge.mentor.dto.StudentResponse;
import com.mentorbridge.mentor.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<StudentResponse> register(@Valid @RequestBody StudentRegisterRequest request) {
        StudentResponse response = studentService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

